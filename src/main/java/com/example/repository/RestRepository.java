package com.example.repository;

public interface RestRepository {
}



//        SELECT
//                Date,
//                GatewayName,
//                Username,
//                vendorid,
//                GatewayId,
//                userId,
//                sub,
//                del,
//                Setup,
//                accountname,
//                companyname,
//SUM(sub) OVER() AS total_submit,
//SUM(del) OVER() AS total_delivery
//FROM sgc_billing
//WHERE Date BETWEEN ? AND ?
//AND (
//        (? = '' OR companyname = ?)
//AND (? = '' OR GatewayName = ?)
//)
//ORDER BY Date DESC;

