package net.one97.paytm.oauth.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p261ig.JmXmcSi;
import p323kg.RFQ3AA8;
import p475pg.U080F;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/oauth/viewmodel/UpdatePasswordViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", SFMiYa.KEY_OLD_PASSWORD, SFMiYa.KEY_NEW_PASSWORD, "", "isLogOutAllDevices", "isPasswordUpgrade", "Landroidx/lifecycle/ZKBAd;", "Lig/JmXmcSi;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "q621agW", "(Ljava/lang/String;Ljava/lang/String;ZZ)Landroidx/lifecycle/ZKBAd;", "Landroidx/lifecycle/AfGFIA;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "_postChangePassword", "wsnPLH", "()Landroidx/lifecycle/ZKBAd;", "postChangePassword", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdatePasswordViewModel extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA _postChangePassword = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p445og.MY3jR {
        public MY3jR() {
            super("changePasswordV2Sv1");
        }

        @Override // p445og.MY3jR
        public void aXYSYCVY(String str, IJRPaytmDataModel iJRPaytmDataModel) {
            UpdatePasswordViewModel.this._postChangePassword.setValue(JmXmcSi.osx7Pl0E(iJRPaytmDataModel, str));
        }

        @Override // p445og.MY3jR
        public void eszJ2B0a(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            UpdatePasswordViewModel.this._postChangePassword.setValue(JmXmcSi.aXYSYCVY(new U080F(i10, iJRPaytmDataModel, networkCustomError), networkCustomError, str));
        }
    }

    public final ZKBAd q621agW(String oldPassword, String newPassword, boolean isLogOutAllDevices, boolean isPasswordUpgrade) {
        Intrinsics.checkNotNullParameter(oldPassword, "oldPassword");
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        RFQ3AA8.sMxPLer(oldPassword, newPassword, Boolean.valueOf(isLogOutAllDevices), Boolean.valueOf(isPasswordUpgrade), new MY3jR());
        return wsnPLH();
    }

    public final ZKBAd wsnPLH() {
        return this._postChangePassword;
    }
}
