package p126e3;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.android.chat.AAnYcst;
import com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH zDWsfFRp;

    public XbU7b(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static N1vNRFSd eLbhX59K(Context context, AAnYcst aAnYcst, MY3jR mY3jR) {
        return new N1vNRFSd(context, aAnYcst, mY3jR);
    }

    public static XbU7b eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        return new XbU7b(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (AAnYcst) this.eLbhX59K.get(), (MY3jR) this.zDWsfFRp.get());
    }
}
