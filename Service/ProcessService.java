package Service;

import DAO.PaymentAccountDAO;
import DTO.PaymentAccountDTO;
import DTO.ProductDTO;
import Entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProcessService {
    PaymentAccountDAO payaccDao = new PaymentAccountDAO();
    public List<PaymentAccountDTO> allAccountHistoryFind() {
        List<Object> objectList = payaccDao.getListAll();
        if (objectList == null) return null;
        List<PaymentAccountDTO> paymentAccountDTOList = new ArrayList<>();
        for (Object o : objectList) {
            PaymentAccountDTO paymentAccountDTO = (PaymentAccountDTO) o;
            paymentAccountDTOList.add(paymentAccountDTO);
        }

        return paymentAccountDTOList;
    }
    public List<PaymentAccountDTO> UserAccountHistoryFind() {
        List<Object> objectList = payaccDao.getOneList();
        if (objectList == null) return null;
        List<PaymentAccountDTO> paymentAccountDTOList = new ArrayList<>();
        for (Object o : objectList) {
            PaymentAccountDTO paymentAccountDTO = (PaymentAccountDTO) o;
            paymentAccountDTOList.add(paymentAccountDTO);
        }

        return paymentAccountDTOList;
    }

}
