package fe6rs;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ItX6BnZf extends arfdww15.QLaNltKD {
    public final a4dh7ol.HicDZW njNibPNp;
    public final /* synthetic */ GMtmhHQ vo5p9AUA;

    public ItX6BnZf(GMtmhHQ gMtmhHQ, a4dh7ol.HicDZW hicDZW) {
        this.vo5p9AUA = gMtmhHQ;
        this.njNibPNp = hicDZW;
    }

    @Override // arfdww15.YcaGN
    public void cn2fu(Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onDeferredLanguageUninstall", new Object[0]);
    }

    @Override // arfdww15.YcaGN
    public final void e0iijGfH(Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onGetSplitsForAppUpdate", new Object[0]);
    }

    @Override // arfdww15.YcaGN
    public void e13FQ6(Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onDeferredLanguageInstall", new Object[0]);
    }

    @Override // arfdww15.YcaGN
    public void eS7gMnr(int i10, Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onGetSession(%d)", Integer.valueOf(i10));
    }

    @Override // arfdww15.YcaGN
    public final void fDw2PHn(int i10, Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onCompleteInstall(%d)", Integer.valueOf(i10));
    }

    public void h50zL1N(List list) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onGetSessionStates", new Object[0]);
    }

    @Override // arfdww15.YcaGN
    public final void k3b39g5(Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        int i10 = bundle.getInt("error_code");
        GMtmhHQ.eLbhX59K.aXYSYCVY("onError(%d)", Integer.valueOf(i10));
        this.njNibPNp.zDWsfFRp(new MY3jR(i10));
    }

    @Override // arfdww15.YcaGN
    public void oFBLnx7(Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onDeferredUninstall", new Object[0]);
    }

    public void r1Qlf(int i10, Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onStartInstall(%d)", Integer.valueOf(i10));
    }

    @Override // arfdww15.YcaGN
    public final void tF6en9aP(Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onCompleteInstallForAppUpdate", new Object[0]);
    }

    public void uYRSwDm(int i10, Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onCancelInstall(%d)", Integer.valueOf(i10));
    }

    @Override // arfdww15.YcaGN
    public void yxejkub(Bundle bundle) {
        this.vo5p9AUA.aXYSYCVY.n84TFkA9(this.njNibPNp);
        GMtmhHQ.eLbhX59K.zDWsfFRp("onDeferredInstall", new Object[0]);
    }
}
