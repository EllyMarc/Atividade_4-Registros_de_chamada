package com.example.atividade4;

import android.net.Uri;
import android.telecom.Call;
import android.telecom.CallScreeningService;
import android.telecom.PhoneAccount;

public class MeuCallScreeningService extends CallScreeningService {

    @Override
    public void onScreenCall(Call.Details callDetails) {

        if (callDetails.getCallDirection()
                != Call.Details.DIRECTION_INCOMING) {
            return;
        }

        // Permite a chamada normalmente
        CallResponse response = new CallResponse.Builder()
                .setDisallowCall(false)
                .setRejectCall(false)
                .setSilenceCall(false)
                .setSkipCallLog(false)
                .setSkipNotification(false)
                .build();

        respondToCall(callDetails, response);

        // Recupera o número recebido
        Uri identificador = callDetails.getHandle();

        if (identificador == null ||
                !PhoneAccount.SCHEME_TEL.equals(identificador.getScheme())) {
            return;
        }

        String numero = identificador.getSchemeSpecificPart();

        if (numero == null || numero.isEmpty()) {
            return;
        }

        // Salva a chamada no banco de dados
        DbHelper dbHelper = new DbHelper(this);
        dbHelper.registroChamada(numero);
    }
}