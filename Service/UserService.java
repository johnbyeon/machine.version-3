package Service;

import DAO.CrudInterface;
import DAO.UserDAO;
import DTO.UserDTO;

import Entity.User;
import Enum.SystemUser;
import Enum.SyetemSleep;
import exception.SHA256;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    CrudInterface userDAO = new UserDAO();
    public void input(UserDTO dto) {
//		System.out.println("데이터 입력 처리 서비스");

        int result = userDAO.insert(UserDTO.fromDto(dto));
        if(result > 0) {
            System.out.println("저장되었습니다.");
        } else {
            System.out.println("저장에 실패했습니다.");
        }
    }


    public List<User> allUserFind() {
        List<Object> objectList = userDAO.getListAll();
        if (objectList == null) return null;
        List<User> userList = new ArrayList<>();
        for (Object o : objectList) {
            User cus = UserDTO.fromDto((UserDTO) o);
            userList.add(cus);
        }
        return userList;

    }


    public List<User> findKeyWord(int keyNum, String userName) {
        List<Object> objectList = userDAO.searchKeyword(keyNum, userName);
        if (objectList == null) return null;
        List<User> userList = new ArrayList<>();
        for (Object o : objectList) {
            User cus = UserDTO.fromDto((UserDTO) o);
            userList.add(cus);
        }
        return userList;
    }

    public User findUserNum(int keyNum) {
        Long objL = (long) keyNum;
        Object object = userDAO.getOne(objL);
        if (object == null) return null;
        else
            return (User) object;
    }
    public void LOGOUT(){
        SystemUser.setUserEnum(SystemUser.TypeEnum.UNKNOWN);
        SystemUser.setUserID("");
        SystemUser.setUser(new User());
    }
    public void update(UserDTO dto){
        int result = userDAO.update(UserDTO.fromDto(dto));
        if(result > 0) {
            System.out.println("저장되었습니다.");
        } else {
            System.out.println("저장에 실패했습니다.");
        }
    }

    public void delete(int userNum) {
//		System.out.println("데이터 입력 처리 서비스");

        int result = userDAO.delete(Long.valueOf(userNum));
        if(result > 0) {
            System.out.println("유저가 성공적으로 삭제 되었습니다.");
        } else {
            System.out.println("유저 삭제에 실패했습니다.");
        }
    }

    public UserDTO searchId(String id) {
//		System.out.println("아이디 검색 처리화면 서비스");
        Object opj = userDAO.getOne(id);
        if(opj == null) {
            System.out.println("없는 유저입니다.");
            return null;
        }
        User user = (User)(userDAO.getOne(id));
        //System.out.println(user.toString());
        return  UserDTO.fromEntity(user);

    }

    public void LOGIN(String id, String pw){
        UserDTO cDto = searchId(id);
        if(cDto ==null) {
            SyetemSleep.shortSleep();

            return;
        }
        String pwEnc = "";
        try {
            pwEnc = SHA256.encrypt(pw);
        } catch (Exception e) {
            SystemUser.setUserEnum(SystemUser.TypeEnum.UNKNOWN);
            System.out.println("로그인 패스워드 암호화 실패 : " +  e.getMessage());

        }
            //현재 로그인한 유저가 누구인지 들고 있기
            SystemUser.setUserID(cDto.getId());
        if(id.equals("admin") && cDto.getPassword().equals(pwEnc)){
            ((UserDAO) userDAO).updateLastDate(cDto.getNum());
            SystemUser.setUserEnum(SystemUser.TypeEnum.ADMIN);
            return;
        }

        if (cDto.getPassword().equals(pwEnc)){
            ((UserDAO) userDAO).updateLastDate(cDto.getNum());
            SystemUser.setUserEnum(SystemUser.TypeEnum.CUSTOMER);
            SystemUser.setUser(UserDTO.fromDto(cDto));
        }else {
            SystemUser.setUserEnum(SystemUser.TypeEnum.UNKNOWN);
            System.out.println("비밀번호가 틀렸습니다.");
            SyetemSleep.shortSleep();
        }

    }
}
