package net.one97.storefront.customviews;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.google.gson.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CustomDialog {
    private static boolean isPromptShown = false;

    public static void showPrompt(Activity activity, String str) {
        if (isPromptShown) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setMessage(str).setPositiveButton("Ok", new DialogInterface.OnClickListener() { // from class: net.one97.storefront.customviews.CustomDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
                CustomDialog.isPromptShown = false;
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.show();
        isPromptShown = true;
    }

    public void open(Context context, JsonObject jsonObject) {
    }
}
