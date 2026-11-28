package M8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.gson.Gson;
import com.paytmbank.ppssdk.cllib.model.BankPPSGTMJsonModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AfGFIA {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, android.graphics.drawable.Drawable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, android.graphics.drawable.Drawable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, android.graphics.drawable.Drawable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, android.graphics.drawable.Drawable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, android.graphics.drawable.Drawable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, android.graphics.drawable.Drawable, java.lang.Object] */
    public static void aXYSYCVY(Context context, UvR31Td logo, B7.RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BankPPSGTMJsonModel bankPPSGTMJsonModel = (BankPPSGTMJsonModel) new Gson().fromJson("{\"ppbl\":\"\",\"ppbl_upi\":\"\",\"ppbl_upi_rupay\":\"\",\"ppbl_colored\":\"\"}", BankPPSGTMJsonModel.class);
        int iOrdinal = logo.ordinal();
        if (iOrdinal == 0) {
            String ppbl_upi_rupay = bankPPSGTMJsonModel != null ? bankPPSGTMJsonModel.getPpbl_upi_rupay() : null;
            if (ppbl_upi_rupay != null && !StringsKt.isBlank(ppbl_upi_rupay)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), bankPPSGTMJsonModel.getPpbl_upi_rupay(), null, 2, null).gbFHS2(null, new S8B65(objectRef, context, callback));
                return;
            }
            ?? EszJ2B0a = eszJ2B0a(context, UvR31Td.PPBL_UPI_RUPAY);
            objectRef.element = EszJ2B0a;
            callback.onSuccess(EszJ2B0a, null);
            return;
        }
        if (iOrdinal == 1) {
            String ppbl_upi = bankPPSGTMJsonModel != null ? bankPPSGTMJsonModel.getPpbl_upi() : null;
            if (ppbl_upi != null && !StringsKt.isBlank(ppbl_upi)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), bankPPSGTMJsonModel.getPpbl_upi(), null, 2, null).gbFHS2(null, new VI3TfJlk(objectRef, context, callback));
                return;
            }
            ?? EszJ2B0a2 = eszJ2B0a(context, UvR31Td.PPBL_UPI);
            objectRef.element = EszJ2B0a2;
            callback.onSuccess(EszJ2B0a2, null);
            return;
        }
        if (iOrdinal == 2) {
            String ppbl = bankPPSGTMJsonModel != null ? bankPPSGTMJsonModel.getPpbl() : null;
            if (ppbl != null && !StringsKt.isBlank(ppbl)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), bankPPSGTMJsonModel.getPpbl(), null, 2, null).gbFHS2(null, new JmXmcSi(objectRef, context, callback));
                return;
            }
            ?? EszJ2B0a3 = eszJ2B0a(context, UvR31Td.PPBL);
            objectRef.element = EszJ2B0a3;
            callback.onSuccess(EszJ2B0a3, null);
            return;
        }
        if (iOrdinal == 3) {
            String ppbl_colored = bankPPSGTMJsonModel != null ? bankPPSGTMJsonModel.getPpbl_colored() : null;
            if (ppbl_colored != null && !StringsKt.isBlank(ppbl_colored)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), bankPPSGTMJsonModel.getPpbl_colored(), null, 2, null).gbFHS2(null, new LksRT6(objectRef, context, callback));
                return;
            }
            ?? EszJ2B0a4 = eszJ2B0a(context, UvR31Td.PPBL_COLORED);
            objectRef.element = EszJ2B0a4;
            callback.onSuccess(EszJ2B0a4, null);
            return;
        }
        if (iOrdinal != 4) {
            if (iOrdinal != 5) {
                throw new NoWhenBranchMatchedException();
            }
            ?? EszJ2B0a5 = eszJ2B0a(context, UvR31Td.PAYTM_COLORED);
            objectRef.element = EszJ2B0a5;
            callback.onSuccess(EszJ2B0a5, null);
            return;
        }
        String ppbl_colored2 = bankPPSGTMJsonModel != null ? bankPPSGTMJsonModel.getPpbl_colored() : null;
        if (ppbl_colored2 != null && !StringsKt.isBlank(ppbl_colored2)) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), bankPPSGTMJsonModel.getPpbl_colored(), null, 2, null).gbFHS2(null, new ItX6BnZf(objectRef, context, callback));
            return;
        }
        ?? EszJ2B0a6 = eszJ2B0a(context, UvR31Td.PAYTM_COLORED);
        objectRef.element = EszJ2B0a6;
        callback.onSuccess(EszJ2B0a6, null);
    }

    public static Drawable eszJ2B0a(Context context, UvR31Td logo) {
        try {
            Intrinsics.checkNotNullParameter(logo, "logo");
            int iOrdinal = logo.ordinal();
            int i10 = (iOrdinal == 2 || iOrdinal == 3 || iOrdinal != 4) ? S9Hj6Bxi.bank_pps_ic_bank_pps__payments_bank_logo_pps : S9Hj6Bxi.bank_pps_ic_bank_pps__payments_bank_logo_pps;
            return fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
