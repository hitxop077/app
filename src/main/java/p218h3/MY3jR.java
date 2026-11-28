package p218h3;

import android.content.Intent;
import android.provider.ContactsContract;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import p524r4.HicDZW;
import p672w2.U080F;
import p701x2.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {
    public static /* synthetic */ Intent aXYSYCVY(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return eszJ2B0a(str, str2, z10);
    }

    public static final boolean eLbhX59K(U080F u080f) {
        Intrinsics.checkNotNullParameter(u080f, "<this>");
        boolean zAreEqual = Intrinsics.areEqual(u080f.fIz14cTt(), ChannelCustomType.Types.P2C.STORE);
        String strEszJ2B0a = N1vNRFSd.MY3jR.eszJ2B0a(u080f.oG3PNj(), null, 1, null);
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        return (StringsKt.isBlank(strEszJ2B0a) || N1vNRFSd.MY3jR.dUI84(u080f.oG3PNj(), null, 1, null) || N1vNRFSd.MY3jR.oZ7qYn(u080f.oG3PNj(), null, 1, null) || zAreEqual || u080f.gGesuy64()) ? false : true;
    }

    public static final Intent eszJ2B0a(String str, String phoneNumber, boolean z10) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intent intent = new Intent(z10 ? "android.intent.action.INSERT_OR_EDIT" : "android.intent.action.INSERT", ContactsContract.Contacts.CONTENT_URI);
        intent.setFlags(268435456);
        if (z10) {
            intent.setType("vnd.android.cursor.item/contact");
        }
        intent.putExtra(HicDZW.KEY_PHONE, phoneNumber);
        intent.putExtra("name", str);
        intent.putExtra("finishActivityOnSaveCompleted", true);
        return intent;
    }
}
