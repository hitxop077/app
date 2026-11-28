package p322kf;

import Je.HicDZW;
import Oa.zP.COsHXoE;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.PreSelectionAlertUiModel;
import net.one97.paytm.moneytransfer.eas_revamp.components.C7hy1o;
import net.one97.paytm.moneytransfer.eas_revamp.components.ComposeList;
import net.one97.paytm.moneytransfer.eas_revamp.models.ui.EduWidgetUIModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p199gf.Gyx10a;
import p291jf.O5Z56VT6;
import p497q7.SFMiYa;
import p504qf.VVpVRy;
import p713xf.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        PRE_SELECTION_BOTTOMSHEET,
        DIALOG_ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: kf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC1491MY3jR implements Je.HicDZW.MY3jR {

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends AbstractC1491MY3jR {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public AAnYcst() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof AAnYcst);
            }

            public int hashCode() {
                return 332693251;
            }

            public String toString() {
                return "CloseInstrumentSheet";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$AXWzg4r */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AXWzg4r extends AbstractC1491MY3jR {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AXWzg4r(String name) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                this.eszJ2B0a = name;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AXWzg4r) && Intrinsics.areEqual(this.eszJ2B0a, ((AXWzg4r) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ShowGalleryScanPopup(name=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$Bv3FS */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class Bv3FS extends AbstractC1491MY3jR {
            public static final Bv3FS eszJ2B0a = new Bv3FS();

            public Bv3FS() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Bv3FS);
            }

            public int hashCode() {
                return 1116146035;
            }

            public String toString() {
                return "OpenIntentCancellationSheet";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$GU39Hcg */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends AbstractC1491MY3jR {
            public static final GU39Hcg eszJ2B0a = new GU39Hcg();

            public GU39Hcg() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof GU39Hcg);
            }

            public int hashCode() {
                return -53919080;
            }

            public String toString() {
                return "NavigateToCL";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$Gyx10a */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class Gyx10a extends AbstractC1491MY3jR {
            public final p291jf.HicDZW eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Gyx10a(p291jf.HicDZW instrumentItem) {
                super(null);
                Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
                this.eszJ2B0a = instrumentItem;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Gyx10a) && Intrinsics.areEqual(this.eszJ2B0a, ((Gyx10a) obj).eszJ2B0a);
            }

            public final p291jf.HicDZW eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ResetMpin(instrumentItem=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$HicDZW */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends AbstractC1491MY3jR {
            public final p168ff.MY3jR aXYSYCVY;
            public final p291jf.HicDZW eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HicDZW(p291jf.HicDZW instrumentItem, p168ff.MY3jR variant) {
                super(null);
                Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
                Intrinsics.checkNotNullParameter(variant, "variant");
                this.eszJ2B0a = instrumentItem;
                this.aXYSYCVY = variant;
            }

            public final p168ff.MY3jR aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof HicDZW)) {
                    return false;
                }
                HicDZW hicDZW = (HicDZW) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && this.aXYSYCVY == hicDZW.aXYSYCVY;
            }

            public final p291jf.HicDZW eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "OpenBioAuthActivationSheet(instrumentItem=" + this.eszJ2B0a + ", variant=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$JQAVH */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH extends AbstractC1491MY3jR {
            public final String aXYSYCVY;
            public final p664vo.RFQ3AA8 eLbhX59K;
            public final String eszJ2B0a;
            public final ContactDetail ivfTYNl;
            public final MPCChatSourceTracker osx7Pl0E;
            public final ReceiverUserState zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JQAVH(String str, String identifier, p664vo.RFQ3AA8 transferMode, ReceiverUserState receiverUserState, ContactDetail payee, MPCChatSourceTracker mpcChatSourceTracker) {
                super(null);
                Intrinsics.checkNotNullParameter(identifier, "identifier");
                Intrinsics.checkNotNullParameter(transferMode, "transferMode");
                Intrinsics.checkNotNullParameter(receiverUserState, "receiverUserState");
                Intrinsics.checkNotNullParameter(payee, "payee");
                Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
                this.eszJ2B0a = str;
                this.aXYSYCVY = identifier;
                this.eLbhX59K = transferMode;
                this.zDWsfFRp = receiverUserState;
                this.ivfTYNl = payee;
                this.osx7Pl0E = mpcChatSourceTracker;
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public final ContactDetail eLbhX59K() {
                return this.ivfTYNl;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof JQAVH)) {
                    return false;
                }
                JQAVH jqavh = (JQAVH) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY) && this.eLbhX59K == jqavh.eLbhX59K && this.zDWsfFRp == jqavh.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, jqavh.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, jqavh.osx7Pl0E);
            }

            public final MPCChatSourceTracker eszJ2B0a() {
                return this.osx7Pl0E;
            }

            public int hashCode() {
                String str = this.eszJ2B0a;
                return ((((((((((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
            }

            public final p664vo.RFQ3AA8 ivfTYNl() {
                return this.eLbhX59K;
            }

            public String toString() {
                return "OpenChat(name=" + this.eszJ2B0a + ", identifier=" + this.aXYSYCVY + ", transferMode=" + this.eLbhX59K + ", receiverUserState=" + this.zDWsfFRp + ", payee=" + this.ivfTYNl + ", mpcChatSourceTracker=" + this.osx7Pl0E + ")";
            }

            public final ReceiverUserState zDWsfFRp() {
                return this.zDWsfFRp;
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$Jg4Z0Io9 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class Jg4Z0Io9 extends AbstractC1491MY3jR {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Jg4Z0Io9(String deeplink) {
                super(null);
                Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                this.eszJ2B0a = deeplink;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Jg4Z0Io9) && Intrinsics.areEqual(this.eszJ2B0a, ((Jg4Z0Io9) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "StartAddBank(deeplink=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$JmXmcSi */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class JmXmcSi extends AbstractC1491MY3jR {
            public static final JmXmcSi eszJ2B0a = new JmXmcSi();

            public JmXmcSi() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof JmXmcSi);
            }

            public int hashCode() {
                return -1614092848;
            }

            public String toString() {
                return "ShowInstrumentRules";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$LNd998w */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends AbstractC1491MY3jR {
            public static final LNd998w eszJ2B0a = new LNd998w();

            public LNd998w() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof LNd998w);
            }

            public int hashCode() {
                return -662571647;
            }

            public String toString() {
                return "DisabledStepTwo";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$Lx1jI */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI extends AbstractC1491MY3jR {
            public static final Lx1jI eszJ2B0a = new Lx1jI();

            public Lx1jI() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Lx1jI);
            }

            public int hashCode() {
                return 2029325131;
            }

            public String toString() {
                return "OpenInstrumentSheet";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1492MY3jR extends AbstractC1491MY3jR {
            public final p291jf.HicDZW eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1492MY3jR(p291jf.HicDZW instrumentItem) {
                super(null);
                Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
                this.eszJ2B0a = instrumentItem;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1492MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C1492MY3jR) obj).eszJ2B0a);
            }

            public final p291jf.HicDZW eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "CheckBalance(instrumentItem=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$N1vNRFSd */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends AbstractC1491MY3jR {
            public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

            public N1vNRFSd() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof N1vNRFSd);
            }

            public int hashCode() {
                return -1864728767;
            }

            public String toString() {
                return "FinishEAS";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$NUIvmoc */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class NUIvmoc extends AbstractC1491MY3jR {
            public static final NUIvmoc eszJ2B0a = new NUIvmoc();

            public NUIvmoc() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof NUIvmoc);
            }

            public int hashCode() {
                return 1699007426;
            }

            public String toString() {
                return "ShowCollectSecurityPopup";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$O5Z56VT6 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class O5Z56VT6 extends AbstractC1491MY3jR {
            public final int aXYSYCVY;
            public final String eLbhX59K;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O5Z56VT6(String errorCode, int i10, String bankName) {
                super(null);
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(bankName, "bankName");
                this.eszJ2B0a = errorCode;
                this.aXYSYCVY = i10;
                this.eLbhX59K = bankName;
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public final int eLbhX59K() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof O5Z56VT6)) {
                    return false;
                }
                O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, o5z56vt6.eszJ2B0a) && this.aXYSYCVY == o5z56vt6.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, o5z56vt6.eLbhX59K);
            }

            public final String eszJ2B0a() {
                return this.eLbhX59K;
            }

            public int hashCode() {
                return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "ShowErrorOnEAS(errorCode=" + this.eszJ2B0a + ", size=" + this.aXYSYCVY + ", bankName=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AbstractC1491MY3jR {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RFQ3AA8);
            }

            public int hashCode() {
                return 130330433;
            }

            public String toString() {
                return "ClosePreSelectionSheet";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$SFMiYa */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class SFMiYa extends AbstractC1491MY3jR {
            public final PreSelectionAlertUiModel eszJ2B0a;

            public SFMiYa(PreSelectionAlertUiModel preSelectionAlertUiModel) {
                super(null);
                this.eszJ2B0a = preSelectionAlertUiModel;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SFMiYa) && Intrinsics.areEqual(this.eszJ2B0a, ((SFMiYa) obj).eszJ2B0a);
            }

            public final PreSelectionAlertUiModel eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                PreSelectionAlertUiModel preSelectionAlertUiModel = this.eszJ2B0a;
                if (preSelectionAlertUiModel == null) {
                    return 0;
                }
                return preSelectionAlertUiModel.hashCode();
            }

            public String toString() {
                return "OpenPreSelectionSheet(preSelectionAlertUiModel=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$U080F */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class U080F extends AbstractC1491MY3jR {
            public static final U080F eszJ2B0a = new U080F();

            public U080F() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof U080F);
            }

            public int hashCode() {
                return -509646649;
            }

            public String toString() {
                return "PaymentValidationSuccess";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$VI3TfJlk */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class VI3TfJlk extends AbstractC1491MY3jR {
            public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

            public VI3TfJlk() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof VI3TfJlk);
            }

            public int hashCode() {
                return 2015606807;
            }

            public String toString() {
                return "RefreshCombination";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$VVpVRy */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class VVpVRy extends AbstractC1491MY3jR {
            public static final VVpVRy eszJ2B0a = new VVpVRy();

            public VVpVRy() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof VVpVRy);
            }

            public int hashCode() {
                return -164521662;
            }

            public String toString() {
                return "OpenIntentPaymentSheet";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$W7Cnq5 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends AbstractC1491MY3jR {
            public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

            public W7Cnq5() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof W7Cnq5);
            }

            public int hashCode() {
                return -1153131421;
            }

            public String toString() {
                return "InvokeAuth";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$XR9Xco */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class XR9Xco extends AbstractC1491MY3jR {
            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XR9Xco(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.eszJ2B0a = error;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof XR9Xco) && Intrinsics.areEqual(this.eszJ2B0a, ((XR9Xco) obj).eszJ2B0a);
            }

            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ValAddError(error=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$MY3jR$XbU7b */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends AbstractC1491MY3jR {
            public static final XbU7b eszJ2B0a = new XbU7b();

            public XbU7b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof XbU7b);
            }

            public int hashCode() {
                return -501620598;
            }

            public String toString() {
                return "InternationalConsentDenied";
            }
        }

        public /* synthetic */ AbstractC1491MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC1491MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends N1vNRFSd {
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String initials, String backgroundColor, String textColor) {
                super(null);
                Intrinsics.checkNotNullParameter(initials, "initials");
                Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
                Intrinsics.checkNotNullParameter(textColor, "textColor");
                this.eszJ2B0a = initials;
                this.aXYSYCVY = backgroundColor;
                this.eLbhX59K = textColor;
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public final String eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AAnYcst)) {
                    return false;
                }
                AAnYcst aAnYcst = (AAnYcst) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "InitialsShown(initials=" + this.eszJ2B0a + ", backgroundColor=" + this.aXYSYCVY + ", textColor=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1493MY3jR extends N1vNRFSd {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1493MY3jR(String str, String loadedUrl) {
                super(null);
                Intrinsics.checkNotNullParameter(loadedUrl, "loadedUrl");
                this.eszJ2B0a = str;
                this.aXYSYCVY = loadedUrl;
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1493MY3jR)) {
                    return false;
                }
                C1493MY3jR c1493MY3jR = (C1493MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c1493MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c1493MY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                String str = this.eszJ2B0a;
                return ((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "ImageShown(originalDisplayUrl=" + this.eszJ2B0a + ", loadedUrl=" + this.aXYSYCVY + ")";
            }
        }

        public /* synthetic */ N1vNRFSd(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public N1vNRFSd() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 implements Je.HicDZW.AAnYcst {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public AAnYcst() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof AAnYcst);
            }

            public int hashCode() {
                return -935707396;
            }

            public String toString() {
                return "AnimateInlineError";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AXWzg4r extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public AXWzg4r(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AXWzg4r) && this.eszJ2B0a == ((AXWzg4r) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "UpdateConversionSheetVisibility(show=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AliKj1I extends RFQ3AA8 {
            public final Integer aXYSYCVY;
            public final String eLbhX59K;
            public final Integer eszJ2B0a;

            public AliKj1I(Integer num, Integer num2, String str) {
                super(null);
                this.eszJ2B0a = num;
                this.aXYSYCVY = num2;
                this.eLbhX59K = str;
            }

            public final Integer aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final Integer eLbhX59K() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AliKj1I)) {
                    return false;
                }
                AliKj1I aliKj1I = (AliKj1I) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, aliKj1I.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aliKj1I.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aliKj1I.eLbhX59K);
            }

            public final String eszJ2B0a() {
                return this.eLbhX59K;
            }

            public int hashCode() {
                Integer num = this.eszJ2B0a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                Integer num2 = this.aXYSYCVY;
                int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str = this.eLbhX59K;
                return iHashCode2 + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "UpdateProceedBtnLogoCta(logo=" + this.eszJ2B0a + ", iconLottie=" + this.aXYSYCVY + ", bgLottie=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Bv3FS extends RFQ3AA8 {
            public final p291jf.AAnYcst eszJ2B0a;

            public Bv3FS(p291jf.AAnYcst aAnYcst) {
                super(null);
                this.eszJ2B0a = aAnYcst;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Bv3FS) && Intrinsics.areEqual(this.eszJ2B0a, ((Bv3FS) obj).eszJ2B0a);
            }

            public final p291jf.AAnYcst eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                p291jf.AAnYcst aAnYcst = this.eszJ2B0a;
                if (aAnYcst == null) {
                    return 0;
                }
                return aAnYcst.hashCode();
            }

            public String toString() {
                return "ShowConversionDetailsSheet(conversionDetails=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class EY5bX extends RFQ3AA8 {
            public final Drawable eszJ2B0a;

            public EY5bX(Drawable drawable) {
                super(null);
                this.eszJ2B0a = drawable;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof EY5bX) && Intrinsics.areEqual(this.eszJ2B0a, ((EY5bX) obj).eszJ2B0a);
            }

            public final Drawable eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                Drawable drawable = this.eszJ2B0a;
                if (drawable == null) {
                    return 0;
                }
                return drawable.hashCode();
            }

            public String toString() {
                return "UpdateVerifiedTagLogo(drawable=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GMtmhHQ extends RFQ3AA8 {
            public final int aXYSYCVY;
            public final p199gf.Gyx10a eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GMtmhHQ(p199gf.Gyx10a stepTwoCtaType, int i10) {
                super(null);
                Intrinsics.checkNotNullParameter(stepTwoCtaType, "stepTwoCtaType");
                this.eszJ2B0a = stepTwoCtaType;
                this.aXYSYCVY = i10;
            }

            public final p199gf.Gyx10a aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof GMtmhHQ)) {
                    return false;
                }
                GMtmhHQ gMtmhHQ = (GMtmhHQ) obj;
                return this.eszJ2B0a == gMtmhHQ.eszJ2B0a && this.aXYSYCVY == gMtmhHQ.aXYSYCVY;
            }

            public final int eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
            }

            public String toString() {
                return "UpdateStepTwoCTAType(stepTwoCtaType=" + this.eszJ2B0a + ", dragThreshold=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends RFQ3AA8 {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GU39Hcg(String updatedValue) {
                super(null);
                Intrinsics.checkNotNullParameter(updatedValue, "updatedValue");
                this.eszJ2B0a = updatedValue;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof GU39Hcg) && Intrinsics.areEqual(this.eszJ2B0a, ((GU39Hcg) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "OnCalculatorValueUpdated(updatedValue=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Gyx10a extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public Gyx10a(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Gyx10a) && this.eszJ2B0a == ((Gyx10a) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "UpdateCalculatorVisibility(isCalculatorVisible=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class H8UuVVi extends RFQ3AA8 {
            public final String eszJ2B0a;

            public H8UuVVi(String str) {
                super(null);
                this.eszJ2B0a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof H8UuVVi) && Intrinsics.areEqual(this.eszJ2B0a, ((H8UuVVi) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                String str = this.eszJ2B0a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "UpdateNote(note=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends RFQ3AA8 {
            public static final HicDZW eszJ2B0a = new HicDZW();

            public HicDZW() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof HicDZW);
            }

            public int hashCode() {
                return -779392947;
            }

            public String toString() {
                return "OnInlineAnimationCompleted";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class IMpOqqn extends RFQ3AA8 {
            public final int aXYSYCVY;
            public final boolean eszJ2B0a;

            public IMpOqqn(boolean z10, int i10) {
                super(null);
                this.eszJ2B0a = z10;
                this.aXYSYCVY = i10;
            }

            public final boolean aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof IMpOqqn)) {
                    return false;
                }
                IMpOqqn iMpOqqn = (IMpOqqn) obj;
                return this.eszJ2B0a == iMpOqqn.eszJ2B0a && this.aXYSYCVY == iMpOqqn.aXYSYCVY;
            }

            public final int eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
            }

            public String toString() {
                return "UpdateNumpadGradientAnimation(showGradientAnimation=" + this.eszJ2B0a + ", loopCount=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class ItX6BnZf extends RFQ3AA8 {
            public final p713xf.W7Cnq5 aXYSYCVY;
            public final p291jf.Gyx10a eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ItX6BnZf(p291jf.Gyx10a profileModel, p713xf.W7Cnq5 w7Cnq5) {
                super(null);
                Intrinsics.checkNotNullParameter(profileModel, "profileModel");
                this.eszJ2B0a = profileModel;
                this.aXYSYCVY = w7Cnq5;
            }

            public final p713xf.W7Cnq5 aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ItX6BnZf)) {
                    return false;
                }
                ItX6BnZf itX6BnZf = (ItX6BnZf) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, itX6BnZf.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, itX6BnZf.aXYSYCVY);
            }

            public final p291jf.Gyx10a eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                int iHashCode = this.eszJ2B0a.hashCode() * 31;
                p713xf.W7Cnq5 w7Cnq5 = this.aXYSYCVY;
                return iHashCode + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode());
            }

            public String toString() {
                return "UpdateProfileData(profileModel=" + this.eszJ2B0a + ", profileModelFromKMM=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH extends RFQ3AA8 {
            public static final JQAVH eszJ2B0a = new JQAVH();

            public JQAVH() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof JQAVH);
            }

            public int hashCode() {
                return 78957127;
            }

            public String toString() {
                return "ProceedClicked";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Jg4Z0Io9 extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public Jg4Z0Io9(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Jg4Z0Io9) && this.eszJ2B0a == ((Jg4Z0Io9) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "UpdateFullScreenShimmer(show=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JmXmcSi extends RFQ3AA8 {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JmXmcSi(String text) {
                super(null);
                Intrinsics.checkNotNullParameter(text, "text");
                this.eszJ2B0a = text;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof JmXmcSi) && Intrinsics.areEqual(this.eszJ2B0a, ((JmXmcSi) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "UpdateConvertedAmount(text=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends RFQ3AA8 {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(String currencySymbol) {
                super(null);
                Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
                this.eszJ2B0a = currencySymbol;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ChangeUIToInternational(currencySymbol=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LksRT6 extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public LksRT6(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LksRT6) && this.eszJ2B0a == ((LksRT6) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "UpdateNoteEditability(isNoteEditable=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI extends RFQ3AA8 {
            public final net.one97.paytm.moneytransfer.eas.model.NUIvmoc eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Lx1jI(net.one97.paytm.moneytransfer.eas.model.NUIvmoc txnSnackBarCollect) {
                super(null);
                Intrinsics.checkNotNullParameter(txnSnackBarCollect, "txnSnackBarCollect");
                this.eszJ2B0a = txnSnackBarCollect;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Lx1jI) && Intrinsics.areEqual(this.eszJ2B0a, ((Lx1jI) obj).eszJ2B0a);
            }

            public final net.one97.paytm.moneytransfer.eas.model.NUIvmoc eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "SetCollectSnackBar(txnSnackBarCollect=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1494MY3jR extends RFQ3AA8 {
            public final String aXYSYCVY;
            public final long eLbhX59K;
            public final String eszJ2B0a;
            public final String zDWsfFRp;

            public /* synthetic */ C1494MY3jR(String str, String str2, long j10, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, j10, str3);
            }

            public final String aXYSYCVY() {
                return this.zDWsfFRp;
            }

            public final long eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1494MY3jR)) {
                    return false;
                }
                C1494MY3jR c1494MY3jR = (C1494MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c1494MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c1494MY3jR.aXYSYCVY) && Kuh1mAB7.dUI84(this.eLbhX59K, c1494MY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, c1494MY3jR.zDWsfFRp);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Kuh1mAB7.yxejkub(this.eLbhX59K)) * 31;
                String str = this.zDWsfFRp;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "AmountChanged(newAmount=" + this.eszJ2B0a + ", previousAmount=" + this.aXYSYCVY + ", textRange=" + Kuh1mAB7.rJCQt16(this.eLbhX59K) + ", newAmountInWords=" + this.zDWsfFRp + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1494MY3jR(String newAmount, String previousAmount, long j10, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(newAmount, "newAmount");
                Intrinsics.checkNotNullParameter(previousAmount, "previousAmount");
                this.eszJ2B0a = newAmount;
                this.aXYSYCVY = previousAmount;
                this.eLbhX59K = j10;
                this.zDWsfFRp = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public N1vNRFSd(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof N1vNRFSd) && this.eszJ2B0a == ((N1vNRFSd) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "DisablePayButton(shouldDisable=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class NUIvmoc extends RFQ3AA8 {
            public final boolean aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NUIvmoc(String note, boolean z10) {
                super(null);
                Intrinsics.checkNotNullParameter(note, "note");
                this.eszJ2B0a = note;
                this.aXYSYCVY = z10;
            }

            public final boolean aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NUIvmoc)) {
                    return false;
                }
                NUIvmoc nUIvmoc = (NUIvmoc) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && this.aXYSYCVY == nUIvmoc.aXYSYCVY;
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
            }

            public String toString() {
                return "UpdateCollectExpiry(note=" + this.eszJ2B0a + ", isExpired=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class O5Z56VT6 extends RFQ3AA8 {
            public final p291jf.O5Z56VT6 eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O5Z56VT6(p291jf.O5Z56VT6 consentUIModel) {
                super(null);
                Intrinsics.checkNotNullParameter(consentUIModel, "consentUIModel");
                this.eszJ2B0a = consentUIModel;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof O5Z56VT6) && Intrinsics.areEqual(this.eszJ2B0a, ((O5Z56VT6) obj).eszJ2B0a);
            }

            public final p291jf.O5Z56VT6 eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "UpdateConsentValue(consentUIModel=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class PGzD6265 extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public PGzD6265(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof PGzD6265) && this.eszJ2B0a == ((PGzD6265) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "UpdateNumpadVisibility(isNumpadVisible=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Qq2TyU2J extends RFQ3AA8 {
            public final EduWidgetUIModel eszJ2B0a;

            public Qq2TyU2J(EduWidgetUIModel eduWidgetUIModel) {
                super(null);
                this.eszJ2B0a = eduWidgetUIModel;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Qq2TyU2J) && Intrinsics.areEqual(this.eszJ2B0a, ((Qq2TyU2J) obj).eszJ2B0a);
            }

            public final EduWidgetUIModel eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                EduWidgetUIModel eduWidgetUIModel = this.eszJ2B0a;
                if (eduWidgetUIModel == null) {
                    return 0;
                }
                return eduWidgetUIModel.hashCode();
            }

            public String toString() {
                return "showEduWidgetOnEAS(eduWidget=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: kf.MY3jR$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1495RFQ3AA8 extends RFQ3AA8 {
            public static final C1495RFQ3AA8 eszJ2B0a = new C1495RFQ3AA8();

            public C1495RFQ3AA8() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C1495RFQ3AA8);
            }

            public int hashCode() {
                return -989818542;
            }

            public String toString() {
                return "BackClicked";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RkdvoZ extends RFQ3AA8 {
            public final boolean aXYSYCVY;
            public final p504qf.VVpVRy eLbhX59K;
            public final boolean eszJ2B0a;
            public final boolean zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RkdvoZ(boolean z10, boolean z11, p504qf.VVpVRy placeholder, boolean z12) {
                super(null);
                Intrinsics.checkNotNullParameter(placeholder, "placeholder");
                this.eszJ2B0a = z10;
                this.aXYSYCVY = z11;
                this.eLbhX59K = placeholder;
                this.zDWsfFRp = z12;
            }

            public final boolean aXYSYCVY() {
                return this.zDWsfFRp;
            }

            public final boolean eLbhX59K() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RkdvoZ)) {
                    return false;
                }
                RkdvoZ rkdvoZ = (RkdvoZ) obj;
                return this.eszJ2B0a == rkdvoZ.eszJ2B0a && this.aXYSYCVY == rkdvoZ.aXYSYCVY && this.eLbhX59K == rkdvoZ.eLbhX59K && this.zDWsfFRp == rkdvoZ.zDWsfFRp;
            }

            public final p504qf.VVpVRy eszJ2B0a() {
                return this.eLbhX59K;
            }

            public int hashCode() {
                return (((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp);
            }

            public String toString() {
                return "UpdateNoteVisibility(isNoteVisible=" + this.eszJ2B0a + ", isNoteEditable=" + this.aXYSYCVY + ", placeholder=" + this.eLbhX59K + ", isAddMessageAtTop=" + this.zDWsfFRp + ")";
            }

            public final boolean zDWsfFRp() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class SFMiYa extends RFQ3AA8 {
            public static final SFMiYa eszJ2B0a = new SFMiYa();

            public SFMiYa() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof SFMiYa);
            }

            public int hashCode() {
                return 973190128;
            }

            public String toString() {
                return "ShowPayLoader";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class U080F extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public U080F(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof U080F) && this.eszJ2B0a == ((U080F) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return COsHXoE.uJJ + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class VI3TfJlk extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public VI3TfJlk(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof VI3TfJlk) && this.eszJ2B0a == ((VI3TfJlk) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "UpdateAmountEditability(isAmountEditable=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class VVpVRy extends RFQ3AA8 {
            public final String eszJ2B0a;

            public VVpVRy(String str) {
                super(null);
                this.eszJ2B0a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof VVpVRy) && Intrinsics.areEqual(this.eszJ2B0a, ((VVpVRy) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                String str = this.eszJ2B0a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "ShowInlineError(errorMsg=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends RFQ3AA8 {
            public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

            public W7Cnq5() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof W7Cnq5);
            }

            public int hashCode() {
                return 1863610187;
            }

            public String toString() {
                return "HidePayLoader";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XR9Xco extends RFQ3AA8 {
            public final ComposeList aXYSYCVY;
            public final Boolean eLbhX59K;
            public final Pair eszJ2B0a;

            public /* synthetic */ XR9Xco(Pair pair, ComposeList composeList, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(pair, composeList, (i10 & 4) != 0 ? null : bool);
            }

            public final Pair aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public final Boolean eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof XR9Xco)) {
                    return false;
                }
                XR9Xco xR9Xco = (XR9Xco) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, xR9Xco.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xR9Xco.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xR9Xco.eLbhX59K);
            }

            public final ComposeList eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
                Boolean bool = this.eLbhX59K;
                return iHashCode + (bool == null ? 0 : bool.hashCode());
            }

            public String toString() {
                return "UpdateInstrumentBottomSheetData(titleSubTitlePair=" + this.eszJ2B0a + ", listOfInstruments=" + this.aXYSYCVY + ", isIccwTransaction=" + this.eLbhX59K + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XR9Xco(Pair titleSubTitlePair, ComposeList listOfInstruments, Boolean bool) {
                super(null);
                Intrinsics.checkNotNullParameter(titleSubTitlePair, "titleSubTitlePair");
                Intrinsics.checkNotNullParameter(listOfInstruments, "listOfInstruments");
                this.eszJ2B0a = titleSubTitlePair;
                this.aXYSYCVY = listOfInstruments;
                this.eLbhX59K = bool;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends RFQ3AA8 {
            public static final XbU7b eszJ2B0a = new XbU7b();

            public XbU7b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof XbU7b);
            }

            public int hashCode() {
                return 1017352665;
            }

            public String toString() {
                return "FocusOnAmountField";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class ZKBAd extends RFQ3AA8 {
            public final List eszJ2B0a;

            public ZKBAd(List list) {
                super(null);
                this.eszJ2B0a = list;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ZKBAd) && Intrinsics.areEqual(this.eszJ2B0a, ((ZKBAd) obj).eszJ2B0a);
            }

            public final List eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                List list = this.eszJ2B0a;
                if (list == null) {
                    return 0;
                }
                return list.hashCode();
            }

            public String toString() {
                return "UpdateSuggestedNotes(suggestedMessages=" + this.eszJ2B0a + ")";
            }
        }

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    @Override // Je.HicDZW
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Pair eszJ2B0a(LNd998w previousState, RFQ3AA8 event) {
        Intrinsics.checkNotNullParameter(previousState, "previousState");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof RFQ3AA8.ItX6BnZf) {
            RFQ3AA8.ItX6BnZf itX6BnZf = (RFQ3AA8.ItX6BnZf) event;
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, itX6BnZf.eszJ2B0a(), itX6BnZf.aXYSYCVY(), false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -7, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.GU39Hcg) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, ((RFQ3AA8.GU39Hcg) event).eszJ2B0a(), false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -32769, 4095, null), null);
        }
        if (Intrinsics.areEqual(event, RFQ3AA8.JQAVH.eszJ2B0a)) {
            return TuplesKt.to(previousState, AbstractC1491MY3jR.Lx1jI.eszJ2B0a);
        }
        if (event instanceof RFQ3AA8.VI3TfJlk) {
            RFQ3AA8.VI3TfJlk vI3TfJlk = (RFQ3AA8.VI3TfJlk) event;
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, vI3TfJlk.eszJ2B0a(), false, false, null, null, null, false, false, null, null, null, null, null, false, vI3TfJlk.eszJ2B0a() ? previousState.wtGiK9b() + 1 : previousState.wtGiK9b(), vI3TfJlk.eszJ2B0a(), null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -393225, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.Gyx10a) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, ((RFQ3AA8.Gyx10a) event).eszJ2B0a(), 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -65537, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.RkdvoZ) {
            RFQ3AA8.RkdvoZ rkdvoZ = (RFQ3AA8.RkdvoZ) event;
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, rkdvoZ.zDWsfFRp(), rkdvoZ.eLbhX59K(), null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, rkdvoZ.eszJ2B0a(), rkdvoZ.aXYSYCVY(), -49, 1023, null), null);
        }
        if (event instanceof RFQ3AA8.ZKBAd) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, ((RFQ3AA8.ZKBAd) event).eszJ2B0a(), false, null, false, -1, 3839, null), null);
        }
        if (event instanceof RFQ3AA8.U080F) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, ((RFQ3AA8.U080F) event).eszJ2B0a(), null, false, -1, 3583, null), null);
        }
        if (event instanceof RFQ3AA8.LksRT6) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, ((RFQ3AA8.LksRT6) event).eszJ2B0a(), null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -33, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.H8UuVVi) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, ((RFQ3AA8.H8UuVVi) event).eszJ2B0a(), null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -65, 4095, null), null);
        }
        if (Intrinsics.areEqual(event, RFQ3AA8.C1495RFQ3AA8.eszJ2B0a)) {
            return TuplesKt.to(previousState, AbstractC1491MY3jR.N1vNRFSd.eszJ2B0a);
        }
        if (event instanceof RFQ3AA8.XR9Xco) {
            RFQ3AA8.XR9Xco xR9Xco = (RFQ3AA8.XR9Xco) event;
            String str = (String) xR9Xco.aXYSYCVY().getFirst();
            List list = (List) xR9Xco.aXYSYCVY().getSecond();
            ComposeList composeListEszJ2B0a = xR9Xco.eszJ2B0a();
            Boolean boolELbhX59K = xR9Xco.eLbhX59K();
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, composeListEszJ2B0a, list, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, str, boolELbhX59K != null ? boolELbhX59K.booleanValue() : previousState.ydGaB1bU(), null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -402659329, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.C1494MY3jR) {
            RFQ3AA8.C1494MY3jR c1494MY3jR = (RFQ3AA8.C1494MY3jR) event;
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, new CWlPQz9u(c1494MY3jR.eszJ2B0a(), c1494MY3jR.eLbhX59K(), (Kuh1mAB7) null, 4, (DefaultConstructorMarker) null), c1494MY3jR.aXYSYCVY(), null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -24577, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.LNd998w) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, true, ((RFQ3AA8.LNd998w) event).eszJ2B0a(), null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -12582913, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.PGzD6265) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, ((RFQ3AA8.PGzD6265) event).eszJ2B0a(), null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -1025, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.IMpOqqn) {
            RFQ3AA8.IMpOqqn iMpOqqn = (RFQ3AA8.IMpOqqn) event;
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, new Pair(Boolean.valueOf(iMpOqqn.aXYSYCVY()), Integer.valueOf(iMpOqqn.eszJ2B0a())), null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -524289, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.VVpVRy) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, ((RFQ3AA8.VVpVRy) event).eszJ2B0a(), true, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -3145729, 4095, null), AbstractC1491MY3jR.AAnYcst.eszJ2B0a);
        }
        if (event instanceof RFQ3AA8.HicDZW) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -2097153, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.AAnYcst) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, true, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -2097153, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.Qq2TyU2J) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, ((RFQ3AA8.Qq2TyU2J) event).eszJ2B0a(), null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -129, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.NUIvmoc) {
            RFQ3AA8.NUIvmoc nUIvmoc = (RFQ3AA8.NUIvmoc) event;
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, !nUIvmoc.aXYSYCVY(), false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, new Pair(nUIvmoc.eszJ2B0a(), Boolean.valueOf(nUIvmoc.aXYSYCVY())), null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -33554945, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.Lx1jI) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, ((RFQ3AA8.Lx1jI) event).eszJ2B0a(), null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -67108865, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.XbU7b) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, previousState.wtGiK9b() + 1, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -131073, 4095, null), null);
        }
        if (Intrinsics.areEqual(event, RFQ3AA8.W7Cnq5.eszJ2B0a)) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, new Pair(Boolean.valueOf(previousState.egsKh() == Gyx10a.SLIDER), previousState.gA0EO().getSecond()), null, false, null, null, null, null, null, false, null, false, IntCompanionObject.MAX_VALUE, 4093, null), null);
        }
        if (Intrinsics.areEqual(event, RFQ3AA8.SFMiYa.eszJ2B0a)) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, true, false, new Pair(Boolean.FALSE, previousState.gA0EO().getSecond()), null, false, null, null, null, null, null, false, null, false, IntCompanionObject.MAX_VALUE, 4093, null), null);
        }
        if (event instanceof RFQ3AA8.Jg4Z0Io9) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, ((RFQ3AA8.Jg4Z0Io9) event).eszJ2B0a(), null, null, null, null, null, false, null, false, -1, 4087, null), null);
        }
        if (event instanceof RFQ3AA8.Bv3FS) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, ((RFQ3AA8.Bv3FS) event).eszJ2B0a(), true, false, false, null, null, false, null, null, null, null, null, false, null, false, -1610612737, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.AXWzg4r) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, ((RFQ3AA8.AXWzg4r) event).eszJ2B0a(), false, false, null, null, false, null, null, null, null, null, false, null, false, -1073741825, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.O5Z56VT6) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, ((RFQ3AA8.O5Z56VT6) event).eszJ2B0a(), null, false, null, false, -1, 3967, null), null);
        }
        if (event instanceof RFQ3AA8.JmXmcSi) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, ((RFQ3AA8.JmXmcSi) event).eszJ2B0a(), null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -16777217, 4095, null), null);
        }
        if (event instanceof RFQ3AA8.N1vNRFSd) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, ((RFQ3AA8.N1vNRFSd) event).eszJ2B0a(), null, null, false, null, null, null, null, null, false, null, false, -1, 4094, null), null);
        }
        if (event instanceof RFQ3AA8.AliKj1I) {
            RFQ3AA8.AliKj1I aliKj1I = (RFQ3AA8.AliKj1I) event;
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, aliKj1I.eLbhX59K(), aliKj1I.aXYSYCVY(), aliKj1I.eszJ2B0a(), null, null, false, null, false, -1, 3983, null), null);
        }
        if (event instanceof RFQ3AA8.EY5bX) {
            return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, ((RFQ3AA8.EY5bX) event).eszJ2B0a(), false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -257, 4095, null), null);
        }
        if (!(event instanceof RFQ3AA8.GMtmhHQ)) {
            throw new NoWhenBranchMatchedException();
        }
        RFQ3AA8.GMtmhHQ gMtmhHQ = (RFQ3AA8.GMtmhHQ) event;
        return TuplesKt.to(LNd998w.aXYSYCVY(previousState, false, null, null, false, false, false, null, null, null, false, false, null, null, null, null, null, false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, new Pair(Boolean.valueOf(gMtmhHQ.aXYSYCVY() == Gyx10a.SLIDER), Float.valueOf(gMtmhHQ.eszJ2B0a() / 100)), gMtmhHQ.aXYSYCVY(), false, gMtmhHQ.aXYSYCVY() == Gyx10a.PROCEED ? Integer.valueOf(NUIvmoc.security_shield) : null, null, null, null, null, false, null, false, -1, 4073, null), null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements HicDZW.RFQ3AA8 {
        public static final C1490MY3jR rrOpSI = new C1490MY3jR(null);
        public final List aNB31q;
        public final p291jf.Gyx10a aXYSYCVY;
        public final boolean bsO5Vo;
        public final String c1pvtY;
        public final Gyx10a ceTXybVl;
        public final boolean d3penA;
        public final String dUI84;
        public final String eImdmIyv;
        public final W7Cnq5 eLbhX59K;
        public final net.one97.paytm.moneytransfer.eas.model.NUIvmoc eTQUrp;
        public final Pair egsKh;
        public final boolean eszJ2B0a;
        public final Integer f4bPf;
        public final boolean fIz14cTt;
        public final boolean fk0tr;
        public final boolean gA0EO;
        public final boolean ivfTYNl;
        public final int jAM6dcNA;
        public final p291jf.AAnYcst jdF33N;
        public final boolean m7KrVcu;
        public final Pair mK94T;
        public final String mTWLV;
        public final Integer myMyVU;
        public final String n84TFkA9;
        public final String nyeBEo;
        public final EduWidgetUIModel oZ7qYn;
        public final boolean osx7Pl0E;
        public final Pair oyaOvpOs;
        public final ComposeList q1ORKN;
        public final boolean qLLw0g;
        public final boolean rJCQt16;
        public final Drawable rjljd6i;
        public final boolean rtsRj;
        public final boolean sMxPLer;
        public final VVpVRy sVizei;
        public final String sgXstV;
        public final List uTIfLNK0;
        public final CWlPQz9u uYRSwDm;
        public final boolean wtGiK9b;
        public final O5Z56VT6 ydGaB1bU;
        public final String yxejkub;
        public final boolean z3luKc;
        public final boolean zDWsfFRp;
        public final boolean zPJpxWz;

        /* JADX INFO: renamed from: kf.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1490MY3jR {
            public /* synthetic */ C1490MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final LNd998w eszJ2B0a() {
                return new LNd998w(true, null, null, false, false, false, null, null, null, true, false, C7hy1o.oyaOvpOs(CollectionsKt.emptyList()), null, null, null, "", false, 0, false, null, null, false, false, null, null, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, null, false, null, false, -40704, 4095, null);
            }

            public C1490MY3jR() {
            }
        }

        public LNd998w(boolean z10, p291jf.Gyx10a gyx10a, W7Cnq5 w7Cnq5, boolean z11, boolean z12, boolean z13, String str, EduWidgetUIModel eduWidgetUIModel, Drawable drawable, boolean z14, boolean z15, ComposeList instrumentItems, List list, CWlPQz9u displayAmount, String str2, String calculationString, boolean z16, int i10, boolean z17, Pair numpadGradientAnimationConfig, String str3, boolean z18, boolean z19, String currencySymbol, String str4, Pair pair, net.one97.paytm.moneytransfer.eas.model.NUIvmoc nUIvmoc, String totalAmountText, boolean z20, p291jf.AAnYcst aAnYcst, boolean z21, boolean z22, boolean z23, Pair showDragger, Gyx10a stepTwoCtaType, boolean z24, Integer num, Integer num2, String str5, O5Z56VT6 o5z56vt6, List list2, boolean z25, VVpVRy messagePlaceholder, boolean z26) {
            Intrinsics.checkNotNullParameter(instrumentItems, "instrumentItems");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(calculationString, "calculationString");
            Intrinsics.checkNotNullParameter(numpadGradientAnimationConfig, "numpadGradientAnimationConfig");
            Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
            Intrinsics.checkNotNullParameter(totalAmountText, "totalAmountText");
            Intrinsics.checkNotNullParameter(showDragger, "showDragger");
            Intrinsics.checkNotNullParameter(stepTwoCtaType, "stepTwoCtaType");
            Intrinsics.checkNotNullParameter(messagePlaceholder, "messagePlaceholder");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = gyx10a;
            this.eLbhX59K = w7Cnq5;
            this.zDWsfFRp = z11;
            this.ivfTYNl = z12;
            this.osx7Pl0E = z13;
            this.dUI84 = str;
            this.oZ7qYn = eduWidgetUIModel;
            this.rjljd6i = drawable;
            this.zPJpxWz = z14;
            this.qLLw0g = z15;
            this.q1ORKN = instrumentItems;
            this.uTIfLNK0 = list;
            this.uYRSwDm = displayAmount;
            this.yxejkub = str2;
            this.mTWLV = calculationString;
            this.rJCQt16 = z16;
            this.jAM6dcNA = i10;
            this.rtsRj = z17;
            this.oyaOvpOs = numpadGradientAnimationConfig;
            this.n84TFkA9 = str3;
            this.bsO5Vo = z18;
            this.sMxPLer = z19;
            this.c1pvtY = currencySymbol;
            this.eImdmIyv = str4;
            this.mK94T = pair;
            this.eTQUrp = nUIvmoc;
            this.nyeBEo = totalAmountText;
            this.wtGiK9b = z20;
            this.jdF33N = aAnYcst;
            this.gA0EO = z21;
            this.fk0tr = z22;
            this.z3luKc = z23;
            this.egsKh = showDragger;
            this.ceTXybVl = stepTwoCtaType;
            this.d3penA = z24;
            this.f4bPf = num;
            this.myMyVU = num2;
            this.sgXstV = str5;
            this.ydGaB1bU = o5z56vt6;
            this.aNB31q = list2;
            this.fIz14cTt = z25;
            this.sVizei = messagePlaceholder;
            this.m7KrVcu = z26;
        }

        public static /* synthetic */ LNd998w aXYSYCVY(LNd998w lNd998w, boolean z10, p291jf.Gyx10a gyx10a, W7Cnq5 w7Cnq5, boolean z11, boolean z12, boolean z13, String str, EduWidgetUIModel eduWidgetUIModel, Drawable drawable, boolean z14, boolean z15, ComposeList composeList, List list, CWlPQz9u cWlPQz9u, String str2, String str3, boolean z16, int i10, boolean z17, Pair pair, String str4, boolean z18, boolean z19, String str5, String str6, Pair pair2, net.one97.paytm.moneytransfer.eas.model.NUIvmoc nUIvmoc, String str7, boolean z20, p291jf.AAnYcst aAnYcst, boolean z21, boolean z22, boolean z23, Pair pair3, Gyx10a gyx10a2, boolean z24, Integer num, Integer num2, String str8, O5Z56VT6 o5z56vt6, List list2, boolean z25, VVpVRy vVpVRy, boolean z26, int i11, int i12, Object obj) {
            return lNd998w.eszJ2B0a((i11 & 1) != 0 ? lNd998w.eszJ2B0a : z10, (i11 & 2) != 0 ? lNd998w.aXYSYCVY : gyx10a, (i11 & 4) != 0 ? lNd998w.eLbhX59K : w7Cnq5, (i11 & 8) != 0 ? lNd998w.zDWsfFRp : z11, (i11 & 16) != 0 ? lNd998w.ivfTYNl : z12, (i11 & 32) != 0 ? lNd998w.osx7Pl0E : z13, (i11 & 64) != 0 ? lNd998w.dUI84 : str, (i11 & 128) != 0 ? lNd998w.oZ7qYn : eduWidgetUIModel, (i11 & 256) != 0 ? lNd998w.rjljd6i : drawable, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lNd998w.zPJpxWz : z14, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lNd998w.qLLw0g : z15, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lNd998w.q1ORKN : composeList, (i11 & 4096) != 0 ? lNd998w.uTIfLNK0 : list, (i11 & 8192) != 0 ? lNd998w.uYRSwDm : cWlPQz9u, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lNd998w.yxejkub : str2, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lNd998w.mTWLV : str3, (i11 & 65536) != 0 ? lNd998w.rJCQt16 : z16, (i11 & 131072) != 0 ? lNd998w.jAM6dcNA : i10, (i11 & 262144) != 0 ? lNd998w.rtsRj : z17, (i11 & 524288) != 0 ? lNd998w.oyaOvpOs : pair, (i11 & 1048576) != 0 ? lNd998w.n84TFkA9 : str4, (i11 & 2097152) != 0 ? lNd998w.bsO5Vo : z18, (i11 & 4194304) != 0 ? lNd998w.sMxPLer : z19, (i11 & 8388608) != 0 ? lNd998w.c1pvtY : str5, (i11 & 16777216) != 0 ? lNd998w.eImdmIyv : str6, (i11 & 33554432) != 0 ? lNd998w.mK94T : pair2, (i11 & 67108864) != 0 ? lNd998w.eTQUrp : nUIvmoc, (i11 & 134217728) != 0 ? lNd998w.nyeBEo : str7, (i11 & 268435456) != 0 ? lNd998w.wtGiK9b : z20, (i11 & 536870912) != 0 ? lNd998w.jdF33N : aAnYcst, (i11 & 1073741824) != 0 ? lNd998w.gA0EO : z21, (i11 & Integer.MIN_VALUE) != 0 ? lNd998w.fk0tr : z22, (i12 & 1) != 0 ? lNd998w.z3luKc : z23, (i12 & 2) != 0 ? lNd998w.egsKh : pair3, (i12 & 4) != 0 ? lNd998w.ceTXybVl : gyx10a2, (i12 & 8) != 0 ? lNd998w.d3penA : z24, (i12 & 16) != 0 ? lNd998w.f4bPf : num, (i12 & 32) != 0 ? lNd998w.myMyVU : num2, (i12 & 64) != 0 ? lNd998w.sgXstV : str8, (i12 & 128) != 0 ? lNd998w.ydGaB1bU : o5z56vt6, (i12 & 256) != 0 ? lNd998w.aNB31q : list2, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lNd998w.fIz14cTt : z25, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lNd998w.sVizei : vVpVRy, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lNd998w.m7KrVcu : z26);
        }

        public final boolean aNB31q() {
            return this.sMxPLer;
        }

        public final Pair bsO5Vo() {
            return this.oyaOvpOs;
        }

        public final String c1pvtY() {
            return this.sgXstV;
        }

        public final List ceTXybVl() {
            return this.aNB31q;
        }

        public final String d3penA() {
            return this.nyeBEo;
        }

        public final String dUI84() {
            return this.mTWLV;
        }

        public final Integer eImdmIyv() {
            return this.myMyVU;
        }

        public final List eLbhX59K() {
            return this.uTIfLNK0;
        }

        public final p291jf.Gyx10a eTQUrp() {
            return this.aXYSYCVY;
        }

        public final Gyx10a egsKh() {
            return this.ceTXybVl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return this.eszJ2B0a == lNd998w.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && this.zDWsfFRp == lNd998w.zDWsfFRp && this.ivfTYNl == lNd998w.ivfTYNl && this.osx7Pl0E == lNd998w.osx7Pl0E && Intrinsics.areEqual(this.dUI84, lNd998w.dUI84) && Intrinsics.areEqual(this.oZ7qYn, lNd998w.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, lNd998w.rjljd6i) && this.zPJpxWz == lNd998w.zPJpxWz && this.qLLw0g == lNd998w.qLLw0g && Intrinsics.areEqual(this.q1ORKN, lNd998w.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, lNd998w.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, lNd998w.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, lNd998w.yxejkub) && Intrinsics.areEqual(this.mTWLV, lNd998w.mTWLV) && this.rJCQt16 == lNd998w.rJCQt16 && this.jAM6dcNA == lNd998w.jAM6dcNA && this.rtsRj == lNd998w.rtsRj && Intrinsics.areEqual(this.oyaOvpOs, lNd998w.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, lNd998w.n84TFkA9) && this.bsO5Vo == lNd998w.bsO5Vo && this.sMxPLer == lNd998w.sMxPLer && Intrinsics.areEqual(this.c1pvtY, lNd998w.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, lNd998w.eImdmIyv) && Intrinsics.areEqual(this.mK94T, lNd998w.mK94T) && Intrinsics.areEqual(this.eTQUrp, lNd998w.eTQUrp) && Intrinsics.areEqual(this.nyeBEo, lNd998w.nyeBEo) && this.wtGiK9b == lNd998w.wtGiK9b && Intrinsics.areEqual(this.jdF33N, lNd998w.jdF33N) && this.gA0EO == lNd998w.gA0EO && this.fk0tr == lNd998w.fk0tr && this.z3luKc == lNd998w.z3luKc && Intrinsics.areEqual(this.egsKh, lNd998w.egsKh) && this.ceTXybVl == lNd998w.ceTXybVl && this.d3penA == lNd998w.d3penA && Intrinsics.areEqual(this.f4bPf, lNd998w.f4bPf) && Intrinsics.areEqual(this.myMyVU, lNd998w.myMyVU) && Intrinsics.areEqual(this.sgXstV, lNd998w.sgXstV) && Intrinsics.areEqual(this.ydGaB1bU, lNd998w.ydGaB1bU) && Intrinsics.areEqual(this.aNB31q, lNd998w.aNB31q) && this.fIz14cTt == lNd998w.fIz14cTt && this.sVizei == lNd998w.sVizei && this.m7KrVcu == lNd998w.m7KrVcu;
        }

        public final LNd998w eszJ2B0a(boolean z10, p291jf.Gyx10a gyx10a, W7Cnq5 w7Cnq5, boolean z11, boolean z12, boolean z13, String str, EduWidgetUIModel eduWidgetUIModel, Drawable drawable, boolean z14, boolean z15, ComposeList instrumentItems, List list, CWlPQz9u displayAmount, String str2, String calculationString, boolean z16, int i10, boolean z17, Pair numpadGradientAnimationConfig, String str3, boolean z18, boolean z19, String currencySymbol, String str4, Pair pair, net.one97.paytm.moneytransfer.eas.model.NUIvmoc nUIvmoc, String totalAmountText, boolean z20, p291jf.AAnYcst aAnYcst, boolean z21, boolean z22, boolean z23, Pair showDragger, Gyx10a stepTwoCtaType, boolean z24, Integer num, Integer num2, String str5, O5Z56VT6 o5z56vt6, List list2, boolean z25, VVpVRy messagePlaceholder, boolean z26) {
            Intrinsics.checkNotNullParameter(instrumentItems, "instrumentItems");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(calculationString, "calculationString");
            Intrinsics.checkNotNullParameter(numpadGradientAnimationConfig, "numpadGradientAnimationConfig");
            Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
            Intrinsics.checkNotNullParameter(totalAmountText, "totalAmountText");
            Intrinsics.checkNotNullParameter(showDragger, "showDragger");
            Intrinsics.checkNotNullParameter(stepTwoCtaType, "stepTwoCtaType");
            Intrinsics.checkNotNullParameter(messagePlaceholder, "messagePlaceholder");
            return new LNd998w(z10, gyx10a, w7Cnq5, z11, z12, z13, str, eduWidgetUIModel, drawable, z14, z15, instrumentItems, list, displayAmount, str2, calculationString, z16, i10, z17, numpadGradientAnimationConfig, str3, z18, z19, currencySymbol, str4, pair, nUIvmoc, totalAmountText, z20, aAnYcst, z21, z22, z23, showDragger, stepTwoCtaType, z24, num, num2, str5, o5z56vt6, list2, z25, messagePlaceholder, z26);
        }

        public final boolean f4bPf() {
            return this.m7KrVcu;
        }

        public final boolean fIz14cTt() {
            return this.osx7Pl0E;
        }

        public final boolean fk0tr() {
            return this.d3penA;
        }

        public final Pair gA0EO() {
            return this.egsKh;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
            p291jf.Gyx10a gyx10a = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (gyx10a == null ? 0 : gyx10a.hashCode())) * 31;
            W7Cnq5 w7Cnq5 = this.eLbhX59K;
            int iHashCode3 = (((((((iHashCode2 + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
            String str = this.dUI84;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            EduWidgetUIModel eduWidgetUIModel = this.oZ7qYn;
            int iHashCode5 = (iHashCode4 + (eduWidgetUIModel == null ? 0 : eduWidgetUIModel.hashCode())) * 31;
            Drawable drawable = this.rjljd6i;
            int iHashCode6 = (((((((iHashCode5 + (drawable == null ? 0 : drawable.hashCode())) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g)) * 31) + this.q1ORKN.hashCode()) * 31;
            List list = this.uTIfLNK0;
            int iHashCode7 = (((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str2 = this.yxejkub;
            int iHashCode8 = (((((((((((iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.mTWLV.hashCode()) * 31) + Boolean.hashCode(this.rJCQt16)) * 31) + Integer.hashCode(this.jAM6dcNA)) * 31) + Boolean.hashCode(this.rtsRj)) * 31) + this.oyaOvpOs.hashCode()) * 31;
            String str3 = this.n84TFkA9;
            int iHashCode9 = (((((((iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.bsO5Vo)) * 31) + Boolean.hashCode(this.sMxPLer)) * 31) + this.c1pvtY.hashCode()) * 31;
            String str4 = this.eImdmIyv;
            int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Pair pair = this.mK94T;
            int iHashCode11 = (iHashCode10 + (pair == null ? 0 : pair.hashCode())) * 31;
            net.one97.paytm.moneytransfer.eas.model.NUIvmoc nUIvmoc = this.eTQUrp;
            int iHashCode12 = (((((iHashCode11 + (nUIvmoc == null ? 0 : nUIvmoc.hashCode())) * 31) + this.nyeBEo.hashCode()) * 31) + Boolean.hashCode(this.wtGiK9b)) * 31;
            p291jf.AAnYcst aAnYcst = this.jdF33N;
            int iHashCode13 = (((((((((((((iHashCode12 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31) + Boolean.hashCode(this.gA0EO)) * 31) + Boolean.hashCode(this.fk0tr)) * 31) + Boolean.hashCode(this.z3luKc)) * 31) + this.egsKh.hashCode()) * 31) + this.ceTXybVl.hashCode()) * 31) + Boolean.hashCode(this.d3penA)) * 31;
            Integer num = this.f4bPf;
            int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.myMyVU;
            int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str5 = this.sgXstV;
            int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
            O5Z56VT6 o5z56vt6 = this.ydGaB1bU;
            int iHashCode17 = (iHashCode16 + (o5z56vt6 == null ? 0 : o5z56vt6.hashCode())) * 31;
            List list2 = this.aNB31q;
            return ((((((iHashCode17 + (list2 != null ? list2.hashCode() : 0)) * 31) + Boolean.hashCode(this.fIz14cTt)) * 31) + this.sVizei.hashCode()) * 31) + Boolean.hashCode(this.m7KrVcu);
        }

        public final String ivfTYNl() {
            return this.yxejkub;
        }

        public final ComposeList jAM6dcNA() {
            return this.q1ORKN;
        }

        public final boolean jdF33N() {
            return this.gA0EO;
        }

        public final boolean m7KrVcu() {
            return this.zPJpxWz;
        }

        public final Integer mK94T() {
            return this.f4bPf;
        }

        public final EduWidgetUIModel mTWLV() {
            return this.oZ7qYn;
        }

        public final boolean myMyVU() {
            return this.fIz14cTt;
        }

        public final boolean n84TFkA9() {
            return this.ivfTYNl;
        }

        public final W7Cnq5 nyeBEo() {
            return this.eLbhX59K;
        }

        public final Pair oZ7qYn() {
            return this.mK94T;
        }

        public final boolean osx7Pl0E() {
            return this.bsO5Vo;
        }

        public final String oyaOvpOs() {
            return this.dUI84;
        }

        public final String q1ORKN() {
            return this.eImdmIyv;
        }

        public final p291jf.AAnYcst qLLw0g() {
            return this.jdF33N;
        }

        public final String rJCQt16() {
            return this.n84TFkA9;
        }

        public final net.one97.paytm.moneytransfer.eas.model.NUIvmoc rjljd6i() {
            return this.eTQUrp;
        }

        public final VVpVRy rtsRj() {
            return this.sVizei;
        }

        public final Drawable sMxPLer() {
            return this.rjljd6i;
        }

        public final boolean sVizei() {
            return this.rtsRj;
        }

        public final boolean sgXstV() {
            return this.rJCQt16;
        }

        public String toString() {
            return "EASState(easLoading=" + this.eszJ2B0a + ", profileModel=" + this.aXYSYCVY + ", profileModelFromKmm=" + this.eLbhX59K + ", amountEditable=" + this.zDWsfFRp + ", noteVisible=" + this.ivfTYNl + ", isNoteEditable=" + this.osx7Pl0E + ", note=" + this.dUI84 + ", eduWidget=" + this.oZ7qYn + ", paytmVerifiedDrawble=" + this.rjljd6i + ", isProceedEnabled=" + this.zPJpxWz + ", isKeyboardVisible=" + this.qLLw0g + ", instrumentItems=" + this.q1ORKN + ", amountBreakup=" + this.uTIfLNK0 + ", displayAmount=" + this.uYRSwDm + ", amountInWords=" + this.yxejkub + ", calculationString=" + this.mTWLV + ", isCalculatorMode=" + this.rJCQt16 + ", shouldAmountFieldFocus=" + this.jAM6dcNA + ", isNumpadVisible=" + this.rtsRj + ", numpadGradientAnimationConfig=" + this.oyaOvpOs + ", errorMessage=" + this.n84TFkA9 + ", animateErrorMessage=" + this.bsO5Vo + ", isInternational=" + this.sMxPLer + ", currencySymbol=" + this.c1pvtY + ", convertedAmountText=" + this.eImdmIyv + ", collectExpiryMsg=" + this.mK94T + ", collectSnackBarCollect=" + this.eTQUrp + ", totalAmountText=" + this.nyeBEo + ", isIccwTransaction=" + this.wtGiK9b + ", conversionDetailsUiModel=" + this.jdF33N + ", showConversionDetailsSheet=" + this.gA0EO + ", showPayLoader=" + this.fk0tr + ", disablePay=" + this.z3luKc + ", showDragger=" + this.egsKh + ", stepTwoCtaType=" + this.ceTXybVl + ", showFullScreenShimmer=" + this.d3penA + ", proceedCtaLogo=" + this.f4bPf + ", proceedCtaIconLottie=" + this.myMyVU + ", proceedCtaBGLottie=" + this.sgXstV + ", consentCBConfig=" + this.ydGaB1bU + ", suggestedNotes=" + this.aNB31q + ", isAddMessageHeaderVisible=" + this.fIz14cTt + ", messagePlaceholder=" + this.sVizei + ", isAddMessageAtTop=" + this.m7KrVcu + ")";
        }

        public final String uTIfLNK0() {
            return this.c1pvtY;
        }

        public final boolean uYRSwDm() {
            return this.z3luKc;
        }

        public final int wtGiK9b() {
            return this.jAM6dcNA;
        }

        public final boolean ydGaB1bU() {
            return this.wtGiK9b;
        }

        public final CWlPQz9u yxejkub() {
            return this.uYRSwDm;
        }

        public final boolean z3luKc() {
            return this.fk0tr;
        }

        public final boolean zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public final O5Z56VT6 zPJpxWz() {
            return this.ydGaB1bU;
        }

        public /* synthetic */ LNd998w(boolean z10, p291jf.Gyx10a gyx10a, W7Cnq5 w7Cnq5, boolean z11, boolean z12, boolean z13, String str, EduWidgetUIModel eduWidgetUIModel, Drawable drawable, boolean z14, boolean z15, ComposeList composeList, List list, CWlPQz9u cWlPQz9u, String str2, String str3, boolean z16, int i10, boolean z17, Pair pair, String str4, boolean z18, boolean z19, String str5, String str6, Pair pair2, net.one97.paytm.moneytransfer.eas.model.NUIvmoc nUIvmoc, String str7, boolean z20, p291jf.AAnYcst aAnYcst, boolean z21, boolean z22, boolean z23, Pair pair3, Gyx10a gyx10a2, boolean z24, Integer num, Integer num2, String str8, O5Z56VT6 o5z56vt6, List list2, boolean z25, VVpVRy vVpVRy, boolean z26, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, gyx10a, w7Cnq5, z11, z12, z13, str, eduWidgetUIModel, (i11 & 256) != 0 ? null : drawable, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z14, z15, composeList, list, (i11 & 8192) != 0 ? new CWlPQz9u("0", 0L, (Kuh1mAB7) null, 6, (DefaultConstructorMarker) null) : cWlPQz9u, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str2, (32768 & i11) != 0 ? "" : str3, (65536 & i11) != 0 ? false : z16, (131072 & i11) != 0 ? 0 : i10, (262144 & i11) != 0 ? true : z17, (524288 & i11) != 0 ? new Pair(Boolean.FALSE, 3) : pair, (1048576 & i11) != 0 ? null : str4, (2097152 & i11) != 0 ? false : z18, (4194304 & i11) != 0 ? false : z19, (8388608 & i11) != 0 ? "₹" : str5, (16777216 & i11) != 0 ? null : str6, (33554432 & i11) != 0 ? null : pair2, (67108864 & i11) != 0 ? null : nUIvmoc, (134217728 & i11) != 0 ? "" : str7, (268435456 & i11) != 0 ? false : z20, (536870912 & i11) != 0 ? null : aAnYcst, (1073741824 & i11) != 0 ? false : z21, (i11 & Integer.MIN_VALUE) != 0 ? false : z22, (i12 & 1) != 0 ? false : z23, (i12 & 2) != 0 ? new Pair(Boolean.FALSE, Float.valueOf(0.75f)) : pair3, (i12 & 4) != 0 ? Gyx10a.PROCEED : gyx10a2, (i12 & 8) != 0 ? false : z24, (i12 & 16) != 0 ? Integer.valueOf(NUIvmoc.security_shield) : num, (i12 & 32) != 0 ? null : num2, (i12 & 64) != 0 ? null : str8, (i12 & 128) != 0 ? null : o5z56vt6, (i12 & 256) != 0 ? null : list2, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z25, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? VVpVRy.TYPE_A_MESSAGE : vVpVRy, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z26);
        }
    }
}
