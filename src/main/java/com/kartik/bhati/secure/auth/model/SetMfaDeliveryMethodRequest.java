package com.kartik.bhati.secure.auth.model;

import com.kartik.bhati.secure.auth.enums.MfaDeliveryMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SetMfaDeliveryMethodRequest {
    private MfaDeliveryMethod deliveryMethod;
}
