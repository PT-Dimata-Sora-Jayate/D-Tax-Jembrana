/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session.bphtb;

/**
 *
 * @author dimata005
 */
/**
 *
 * @author dimata005
 */
/* java package */
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbRaversalIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotaxold;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbRaversalIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentRetribusi;
import java.sql.*;

/* package qdep */  
import com.dimata.qdep.db.*;

public class SessSimpatdaBphtb {
    
    public static boolean checkPaymentBphtb(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentBphtbIprotax.TBL_PAYMENTBPHTBIPROTAX
                    + " WHERE "
                    + PstPaymentBphtbIprotax.fieldNames[PstPaymentBphtbIprotax.FLD_NOTRANSAKSIBYRBANK] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP BPHTB >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
	
}
