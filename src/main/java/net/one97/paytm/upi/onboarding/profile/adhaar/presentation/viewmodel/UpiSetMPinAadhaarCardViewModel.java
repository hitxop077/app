package net.one97.paytm.upi.onboarding.profile.adhaar.presentation.viewmodel;

import android.content.Context;
import androidx.lifecycle.Q5YIo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;
import net.one97.paytm.upi.common.util.UpiSetPinHelper;
import net.one97.paytm.upi.common.util.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/viewmodel/UpiSetMPinAadhaarCardViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Landroid/content/Context;", "context", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "", "aadhaarNumber", "", "formats", "", "wsnPLH", "(Landroid/content/Context;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;Ljava/lang/String;Ljava/util/List;)V", "Lnet/one97/paytm/upi/common/util/UpiSetPinHelper;", "njNibPNp", "Lnet/one97/paytm/upi/common/util/UpiSetPinHelper;", "setPinHelper", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/viewmodel/UpiSetMPinAadhaarCardViewModel$MY3jR;", "vo5p9AUA", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_aadhaarDataState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "gmzPK", "Lkotlinx/coroutines/flow/CWlPQz9u;", "q621agW", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "aadhaarDataState", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetMPinAadhaarCardViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final CWlPQz9u aadhaarDataState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UpiSetPinHelper setPinHelper;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ItX6BnZf _aadhaarDataState;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ZKBAd {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void aXYSYCVY() {
            UpiSetMPinAadhaarCardViewModel.this._aadhaarDataState.setValue(MY3jR.W7Cnq5.eszJ2B0a);
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void eLbhX59K() {
            UpiSetMPinAadhaarCardViewModel.this._aadhaarDataState.setValue(MY3jR.C2050MY3jR.eszJ2B0a);
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void eszJ2B0a() {
            UpiSetMPinAadhaarCardViewModel.this._aadhaarDataState.setValue(MY3jR.N1vNRFSd.eszJ2B0a);
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void onError(N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            UpiSetMPinAadhaarCardViewModel.this._aadhaarDataState.setValue(new MY3jR.AAnYcst(error));
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void onRequestStart() {
            UpiSetMPinAadhaarCardViewModel.this._aadhaarDataState.setValue(MY3jR.XbU7b.eszJ2B0a);
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void zDWsfFRp(List credentialsList, UpiPluginAOTPSupportDataModel aotpSupportDataModel) {
            Intrinsics.checkNotNullParameter(credentialsList, "credentialsList");
            Intrinsics.checkNotNullParameter(aotpSupportDataModel, "aotpSupportDataModel");
            UpiSetMPinAadhaarCardViewModel.this._aadhaarDataState.setValue(new MY3jR.LNd998w(credentialsList, aotpSupportDataModel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.eszJ2B0a = error;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }

            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends MY3jR {
            public final UpiPluginAOTPSupportDataModel aXYSYCVY;
            public final List eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(List credentialsList, UpiPluginAOTPSupportDataModel aotpSupportDataModel) {
                super(null);
                Intrinsics.checkNotNullParameter(credentialsList, "credentialsList");
                Intrinsics.checkNotNullParameter(aotpSupportDataModel, "aotpSupportDataModel");
                this.eszJ2B0a = credentialsList;
                this.aXYSYCVY = aotpSupportDataModel;
            }

            public final List aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
            }

            public final UpiPluginAOTPSupportDataModel eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "ParseResult(credentialsList=" + this.eszJ2B0a + lqJkkIVotwJU.FFt + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.viewmodel.UpiSetMPinAadhaarCardViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2050MY3jR extends MY3jR {
            public static final C2050MY3jR eszJ2B0a = new C2050MY3jR();

            public C2050MY3jR() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends MY3jR {
            public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

            public N1vNRFSd() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends MY3jR {
            public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

            public W7Cnq5() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends MY3jR {
            public static final XbU7b eszJ2B0a = new XbU7b();

            public XbU7b() {
                super(null);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public UpiSetMPinAadhaarCardViewModel() {
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(MY3jR.RFQ3AA8.eszJ2B0a);
        this._aadhaarDataState = itX6BnZfEszJ2B0a;
        this.aadhaarDataState = itX6BnZfEszJ2B0a;
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final CWlPQz9u getAadhaarDataState() {
        return this.aadhaarDataState;
    }

    public final void wsnPLH(Context context, net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails, String aadhaarNumber, List formats) {
        String vpa;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aadhaarNumber, "aadhaarNumber");
        Intrinsics.checkNotNullParameter(formats, "formats");
        if (formats.isEmpty()) {
            this._aadhaarDataState.setValue(new MY3jR.AAnYcst(new N1vNRFSd()));
            return;
        }
        this.setPinHelper = new UpiSetPinHelper.AAnYcst(context, new AAnYcst()).eLbhX59K(UpiSetMPinAadhaarCardViewModel.class.getName()).zDWsfFRp(UpiSetMPinAadhaarCardViewModel.class.getName()).ivfTYNl(userUpiDetails).aXYSYCVY(3).eszJ2B0a();
        String strFIz14cTt = ZTkvew3.fIz14cTt();
        String str = (String) formats.get(0);
        String strMTWLV = UpiUtilsKT.mTWLV(System.currentTimeMillis());
        Intrinsics.checkNotNull(strFIz14cTt);
        if (userUpiDetails == null || (vpa = userUpiDetails.getVpa()) == null) {
            vpa = "";
        }
        UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel = new UpiPluginAOTPSupportDataModel(str, aadhaarNumber, "BANK_UIDAI", strMTWLV, strFIz14cTt, "", false, false, vpa, false, 704, null);
        UpiSetPinHelper upiSetPinHelper = this.setPinHelper;
        if (upiSetPinHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setPinHelper");
            upiSetPinHelper = null;
        }
        upiSetPinHelper.sMxPLer(upiPluginAOTPSupportDataModel);
    }
}
