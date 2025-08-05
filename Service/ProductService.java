package Service;

import DAO.CrudInterface;
import DAO.ProductDAO;
import DTO.ProductDTO;
import DTO.UserDTO;
import Entity.Product;
import Entity.User;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    CrudInterface dao = new ProductDAO();
    public  int UserBuyProduct(ProductDTO dto) {
        int result = 0;
        result = ((ProductDAO) dao).updateUserBuy(dto);
        if (result > 0) {
            System.out.println("제품이 차감되었습니다.");
        } else {
            System.out.println("제품 차감 실패!");
        }
        return result;
    }


    public void input(ProductDTO dto) {
//		System.out.println("데이터 입력 처리 서비스");
        int result = dao.insert(ProductDTO.fromDto(dto));
        if(result > 0) {
            System.out.println("저장되었습니다.");
        } else {
            System.out.println("저장에 실패했습니다.");
        }
    }
    public void update(ProductDTO dto){
        int result = dao.update(ProductDTO.fromDto(dto));
        if(result > 0) {
            System.out.println("저장되었습니다.");
        } else {
            System.out.println("저장에 실패했습니다.");
        }
    }
    public List<Product> allProductFined() {
        List<Object> objectList = dao.getListAll();
        if (objectList == null) return null;
        List<Product> productList = new ArrayList<>();
        for (Object o : objectList) {
            Product product = ProductDTO.fromDto((ProductDTO) o);
            productList.add(product);
        }

        return productList;
    }
    public void delete(int productNum) {
//		System.out.println("데이터 입력 처리 서비스");

        int result = dao.delete(Long.valueOf(productNum));
        if(result > 0) {
            System.out.println("제품이 성공적으로 삭제 되었습니다.");
        } else {
            System.out.println("제품 삭제에 실패했습니다.");
        }
    }
    public List<Product> findKeyWord(int keyNum, String userName){
        List<Object> objectList = dao.searchKeyword(keyNum,userName);
        if(objectList == null) return null;
        List<Product> productList = new ArrayList<>();
        for(Object o:objectList) {
            Product cus  = ProductDTO.fromDto((ProductDTO)o);
            productList.add(cus);
        }
        return productList;
    }
    public Product findProduct(int keyNum) {
        Long objL = (long) keyNum;
        Object object = dao.getOne(objL);
        if (object == null) return null;
        else
            return (Product) object;
    }
}
