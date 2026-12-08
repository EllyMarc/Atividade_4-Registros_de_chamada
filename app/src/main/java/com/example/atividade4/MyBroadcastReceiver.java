package com.example.atividade4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.util.Log;

public class MyBroadcastReceiver extends BroadcastReceiver {

    private static final String TAG = "MyBroadcastReceiver";

    public static final String ACAO_ATUALIZAR_LISTA =
            "com.example.atividade4.LISTA_ATUALIZADA";

    private static boolean chamadaRegistrada = false;

    @Override
    public void onReceive(Context context, Intent intent) {

        if (TelephonyManager.ACTION_PHONE_STATE_CHANGED.equals(intent.getAction())) {

            String estado = intent.getStringExtra(TelephonyManager.EXTRA_STATE);

            // Verifica se o telefone está recebendo uma chamada
            if (TelephonyManager.EXTRA_STATE_RINGING.equals(estado)) {

                // não permite registrar a mesma chamada mais de uma vez
                if (chamadaRegistrada) {
                    return;
                }

                chamadaRegistrada = true;

                String numeroTel = intent.getStringExtra(
                        TelephonyManager.EXTRA_INCOMING_NUMBER
                );

                if (numeroTel == null || numeroTel.isEmpty()) {
                    Log.w(TAG, "Número da chamada não identificado");
                    return;
                }

                Log.d(TAG, "Chamada recebida: " + numeroTel);

                DbHelper dbHelper = new DbHelper(context);
                dbHelper.registroChamada(numeroTel);

                // Avisa que a lista precisa ser atualizada
                Intent updateIntent = new Intent(ACAO_ATUALIZAR_LISTA);
                updateIntent.setPackage(context.getPackageName());
                context.sendBroadcast(updateIntent);

                Log.d(TAG, "Lista de contatos atualizada");

            } else if (TelephonyManager.EXTRA_STATE_IDLE.equals(estado)) {

                // Libera o registro para a próxima chamada
                chamadaRegistrada = false;
            }
        }
    }
}