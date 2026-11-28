package com.paytm.android.ebd.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.paytm.android.ebd.utils.BcXKTU;
import com.paytm.android.ebd.utils.U080F;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001:\u0001xB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0014J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0014J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0014J\u0015\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0014J\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0014J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0014J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u0014J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u000f¢\u0006\u0004\b/\u0010*J\u0015\u00101\u001a\u00020\u000f2\u0006\u00100\u001a\u00020+¢\u0006\u0004\b1\u0010.J\u0017\u00103\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b3\u0010\u0014J\r\u00104\u001a\u00020\u000f¢\u0006\u0004\b4\u0010*J\r\u00105\u001a\u00020\u000f¢\u0006\u0004\b5\u0010*J\u0017\u00107\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b7\u0010\u0014J!\u00109\u001a\u00020\u000f2\b\u00108\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020+2\u0006\u0010<\u001a\u00020+¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u0006¢\u0006\u0004\b@\u0010\u0014J\u0015\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020+¢\u0006\u0004\bB\u0010.J\r\u0010C\u001a\u00020\u000f¢\u0006\u0004\bC\u0010*J\r\u0010D\u001a\u00020\u000f¢\u0006\u0004\bD\u0010*J\r\u0010E\u001a\u00020\u000f¢\u0006\u0004\bE\u0010*J!\u0010F\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bF\u0010:J\u0015\u0010H\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u0006¢\u0006\u0004\bH\u0010\u0014J\u0015\u0010J\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010\u0014J\r\u0010K\u001a\u00020\u000f¢\u0006\u0004\bK\u0010*J\r\u0010L\u001a\u00020\u000f¢\u0006\u0004\bL\u0010*J\u0015\u0010N\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u0006¢\u0006\u0004\bN\u0010\u0014J\u0015\u0010O\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u0006¢\u0006\u0004\bO\u0010\u0014J\r\u0010P\u001a\u00020\u000f¢\u0006\u0004\bP\u0010*J\u0015\u0010R\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u0006¢\u0006\u0004\bR\u0010\u0014J\u0015\u0010T\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020+¢\u0006\u0004\bT\u0010.J%\u0010Y\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020+¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b[\u0010\bJ\u000f\u0010\\\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\\\u0010\bJ\u000f\u0010]\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b]\u0010\bR\u0018\u0010`\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010_R\u0018\u0010f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010_R\u0018\u0010h\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010_R\u0018\u0010j\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010_R\u0018\u0010l\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010_R\u0018\u0010n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010_R\u0016\u0010q\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010_R\u0018\u0010w\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010_¨\u0006y"}, d2 = {"Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", "getCategory", "()Ljava/lang/String;", "getScreenName", "eventDescription", "Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel$MY3jR;", "ueK9oLv", "(Ljava/lang/String;)Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel$MY3jR;", "pulseEvent", "", "lLajV96G", "(Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel$MY3jR;)V", "status", "uGNMI", "(Ljava/lang/String;)V", "gUh8W", "m8rcW6", "trigger", "lJEvO", "state", "kwniG", "found", "nTsRtF9", "method", "kYt7w", "api", "eGN7m5", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "eeGvX4e", "(J)V", "category", "rJZoEBN", "screen", "mK94T", "cS1hSU", "()V", "", "isNew", "xaBTL6e", "(Z)V", "hOufK", "isAccountNumberFilled", "fxjjp3L", Constants.EVENTS_BANK_NAME, "dQccS3", "rGuJugJ", "lRish", AddMoneyConstants.THIRD_PARTY_ERROR, "aaT6EaG", "fromWhereItsStarted", "rOicYIrx", "(Ljava/lang/String;Ljava/lang/String;)V", "isSuccess", "isNameEditable", "vtWRdB6", "(ZZ)V", "fieldChanged", "lAA5v0F", "ifscShown", "mdZSo", "pRC4y", "wsnPLH", "q621agW", "mO2eijT", "validationResult", "vZ7b2", "dataFound", "hdY4U1I", "bbHLTg0", "t6NhO2", "mode", "pYrsb", "znIff", "p5ixf7A", "switch", "hk3cm", SFMiYa.WEEX_VIEW_VISIBLE_KEY, "kHUok5hr", "", "position", "customType", "isPinned", "zY0gbzI", "(ILjava/lang/String;Z)V", "n40GqHTQ", "i8UtiT", "vY04b", "njNibPNp", "Ljava/lang/String;", "nameVerificationState", "vo5p9AUA", "ifscSelectionMethod", "gmzPK", "userNameEntryStatus", "zYD7SXW6", "ifscEntryStatus", "xINpNt2d", "accNumberEntryStatus", "fdmP9GD", "copyPasteSheetTrigger", "vskcqLTQ", "dataFoundFromClipboard", "pz7TsV", "nameVerificationAPI", "dNE3s", "J", "overallNAmeVerificationTime", "i2VlO", "Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel$MY3jR;", "zigsCJW", TxnTagBottomSheetV3.EVENT_CATEGORY, "ca3iT", "screenName", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EBDAnalyticsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String screenName;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public long overallNAmeVerificationTime;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String copyPasteSheetTrigger;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String userNameEntryStatus;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public MY3jR pulseEvent;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String nameVerificationState;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String nameVerificationAPI;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String ifscSelectionMethod;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String dataFoundFromClipboard;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String accNumberEntryStatus;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String ifscEntryStatus;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String eventCategory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EBDAnalyticsViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.nameVerificationState = BcXKTU.eszJ2B0a.k3b39g5();
    }

    private final String getCategory() {
        String str = this.eventCategory;
        return str == null ? "NA" : str;
    }

    private final String getScreenName() {
        String str = this.screenName;
        return str == null ? "NA" : str;
    }

    public final void aaT6EaG(String error) {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("proceed clicked to verify/fetch name"), null, null, null, U080F.eszJ2B0a.mK94T(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, null, error, null, null, null, null, null, 2015, null));
    }

    public final void bbHLTg0() {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("paste sheet opened"), null, null, null, U080F.eszJ2B0a.bsO5Vo(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, this.copyPasteSheetTrigger, null, null, null, null, null, null, 2031, null));
    }

    public final void cS1hSU() {
        lLajV96G(MY3jR.aXYSYCVY(ueK9oLv("Screen Load"), null, null, null, U080F.eszJ2B0a.jAM6dcNA(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void dQccS3(String bankName) {
        MY3jR mY3jRAXYSYCVY = MY3jR.aXYSYCVY(ueK9oLv("change bank  clicked (or bank field with bank entered)"), null, null, null, U080F.eszJ2B0a.zDWsfFRp(), null, null, null, null, null, null, null, 2039, null);
        String str = this.nameVerificationState;
        BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(mY3jRAXYSYCVY, null, null, null, null, Intrinsics.areEqual(str, bcXKTU.k3b39g5()) ? bcXKTU.k3b39g5() : bcXKTU.bYzRfh(), null, null, null, null, null, null, 2031, null), null, null, null, null, null, null, bankName, null, null, null, null, 1983, null));
    }

    public final void eGN7m5(String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.nameVerificationAPI = api;
    }

    public final void eeGvX4e(long time) {
        this.overallNAmeVerificationTime = time;
    }

    public final void fxjjp3L(boolean isAccountNumberFilled) {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("Bank/IFSC field clicked (bank will not be selected at that time)"), null, null, null, U080F.eszJ2B0a.eLbhX59K(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, isAccountNumberFilled ? BcXKTU.eszJ2B0a.nCkWf() : BcXKTU.eszJ2B0a.wzitIAJ8(), null, null, null, null, null, null, 2031, null));
    }

    public final void gUh8W(String status) {
        this.ifscEntryStatus = status;
    }

    public final void hOufK() {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("User taps back (either button or swipe or OS button)"), null, null, null, U080F.eszJ2B0a.aXYSYCVY(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, this.nameVerificationState, null, null, null, null, null, null, 2031, null));
    }

    public final void hdY4U1I(String dataFound) {
        Intrinsics.checkNotNullParameter(dataFound, "dataFound");
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("automatically detected details"), null, null, null, U080F.eszJ2B0a.ivfTYNl(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, null, dataFound, null, null, null, null, null, 2015, null));
    }

    public final void hk3cm(String str) {
        Intrinsics.checkNotNullParameter(str, "switch");
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("keypad type switched"), null, null, null, U080F.eszJ2B0a.mTWLV(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, str, null, null, null, null, null, null, 2031, null));
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final String getUserNameEntryStatus() {
        return this.userNameEntryStatus;
    }

    public final void kHUok5hr(boolean visible) {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("recent bank transactions visible"), null, null, null, U080F.eszJ2B0a.rJCQt16(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, String.valueOf(visible), null, null, null, null, null, null, 2031, null));
    }

    public final void kYt7w(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.ifscSelectionMethod = method;
    }

    public final void kwniG(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.nameVerificationState = state;
    }

    public final void lAA5v0F(String fieldChanged) {
        Intrinsics.checkNotNullParameter(fieldChanged, "fieldChanged");
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("Details changed after name verification"), null, null, null, U080F.eszJ2B0a.eszJ2B0a(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, fieldChanged, null, null, null, null, null, null, 2031, null));
    }

    public final void lJEvO(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.copyPasteSheetTrigger = trigger;
    }

    public final void lLajV96G(MY3jR pulseEvent) {
        p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().zDWsfFRp().pIeOLUO0(pulseEvent);
    }

    public final void lRish() {
        lLajV96G(MY3jR.aXYSYCVY(ueK9oLv("find IFSC returned with an IFSC"), null, null, null, U080F.eszJ2B0a.qLLw0g(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void m8rcW6(String status) {
        this.accNumberEntryStatus = status;
    }

    public final void mK94T(String screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screenName = screen;
    }

    public final void mO2eijT(String bankName, String error) {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("Pay/Save and pay clicked"), null, null, null, null, null, error, null, null, null, null, null, 2015, null), null, null, null, null, null, null, bankName, null, null, null, null, 1983, null), null, null, null, U080F.eszJ2B0a.eImdmIyv(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void mdZSo(boolean ifscShown) {
        MY3jR mY3jRAXYSYCVY = MY3jR.aXYSYCVY(ueK9oLv("Confirm BottomSheet opened"), null, null, null, U080F.eszJ2B0a.oZ7qYn(), null, null, null, null, null, null, null, 2039, null);
        BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
        lLajV96G(MY3jR.aXYSYCVY(mY3jRAXYSYCVY, null, null, null, null, ifscShown ? bcXKTU.hykDcAq() : bcXKTU.jAMNa31d(), null, null, null, null, null, null, 2031, null));
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final String getAccNumberEntryStatus() {
        return this.accNumberEntryStatus;
    }

    public final void nTsRtF9(String found) {
        Intrinsics.checkNotNullParameter(found, "found");
        this.dataFoundFromClipboard = found;
    }

    public final void p5ixf7A() {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("clipboard message cleared"), null, null, null, U080F.eszJ2B0a.uTIfLNK0(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, this.copyPasteSheetTrigger, null, null, null, null, null, null, 2031, null), null, null, null, null, null, this.dataFoundFromClipboard, null, null, null, null, null, 2015, null));
    }

    public final void pRC4y() {
        lLajV96G(MY3jR.aXYSYCVY(ueK9oLv("Confirm bottom sheet proceed clicked"), null, null, null, U080F.eszJ2B0a.rjljd6i(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void pYrsb(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("text pasted in bottomsheet"), null, null, null, U080F.eszJ2B0a.sMxPLer(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, this.copyPasteSheetTrigger, null, null, null, null, null, null, 2031, null), null, null, null, null, null, mode, null, null, null, null, null, 2015, null));
    }

    public final void q621agW() {
        lLajV96G(MY3jR.aXYSYCVY(ueK9oLv("Confirm bottom sheet edit clicked"), null, null, null, U080F.eszJ2B0a.osx7Pl0E(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void rGuJugJ() {
        lLajV96G(MY3jR.aXYSYCVY(ueK9oLv("find IFSC is clicked"), null, null, null, U080F.eszJ2B0a.zPJpxWz(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void rJZoEBN(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.eventCategory = category;
    }

    public final void rOicYIrx(String fromWhereItsStarted, String bankName) {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("Name verification Started"), null, null, null, U080F.eszJ2B0a.oyaOvpOs(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, fromWhereItsStarted, null, null, null, null, null, null, 2031, null), null, null, null, null, null, null, bankName, null, null, null, null, 1983, null));
    }

    public final void t6NhO2() {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("paste sheet is dismissed"), null, null, null, U080F.eszJ2B0a.n84TFkA9(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, this.copyPasteSheetTrigger, null, null, null, null, null, null, 2031, null));
    }

    public final void uGNMI(String status) {
        this.userNameEntryStatus = status;
    }

    public final MY3jR ueK9oLv(String eventDescription) {
        String str;
        MY3jR mY3jR = this.pulseEvent;
        if (mY3jR != null) {
            str = eventDescription;
            MY3jR mY3jRAXYSYCVY = MY3jR.aXYSYCVY(mY3jR, null, str, null, null, null, null, null, null, null, null, null, 2045, null);
            if (mY3jRAXYSYCVY != null) {
                return mY3jRAXYSYCVY;
            }
        } else {
            str = eventDescription;
        }
        return new MY3jR(getCategory(), str, getScreenName(), "", null, null, null, this.userNameEntryStatus, this.accNumberEntryStatus, this.ifscEntryStatus, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final String getIfscEntryStatus() {
        return this.ifscEntryStatus;
    }

    public final void vZ7b2(String validationResult) {
        Intrinsics.checkNotNullParameter(validationResult, "validationResult");
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("ifsc is validated"), null, null, null, null, validationResult, null, null, null, null, null, null, 2031, null), null, null, null, U080F.eszJ2B0a.q1ORKN(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void vtWRdB6(boolean isSuccess, boolean isNameEditable) {
        MY3jR mY3jRAXYSYCVY = MY3jR.aXYSYCVY(ueK9oLv("Name verification result"), null, null, null, U080F.eszJ2B0a.rtsRj(), null, null, null, null, null, null, null, 2039, null);
        BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(mY3jRAXYSYCVY, null, null, null, null, isSuccess ? bcXKTU.hk3cm() : bcXKTU.pCNha(), null, null, null, null, null, null, 2031, null), null, null, null, null, null, this.nameVerificationAPI, null, null, null, null, null, 2015, null), null, null, null, null, null, null, String.valueOf(this.overallNAmeVerificationTime), null, null, null, null, 1983, null), null, null, null, null, null, null, null, null, null, null, isNameEditable ? "editable" : "non-editable", 1023, null));
    }

    public final void wsnPLH() {
        lLajV96G(MY3jR.aXYSYCVY(ueK9oLv("Confirm bottom sheet edit clicked"), null, null, null, U080F.eszJ2B0a.dUI84(), null, null, null, null, null, null, null, 2039, null));
    }

    public final void xaBTL6e(boolean isNew) {
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("Copy-Paste Impression"), null, null, null, U080F.eszJ2B0a.yxejkub(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, String.valueOf(isNew), null, null, null, null, null, null, 2031, null));
    }

    public final void zY0gbzI(int position, String customType, boolean isPinned) {
        String customType2 = customType;
        Intrinsics.checkNotNullParameter(customType2, "customType");
        MY3jR mY3jRAXYSYCVY = MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("recent bank transaction click"), null, null, null, U080F.eszJ2B0a.uYRSwDm(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, String.valueOf(position), null, null, null, null, null, null, 2031, null);
        if (isPinned) {
            customType2 = customType2 + "_pinned";
        }
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(mY3jRAXYSYCVY, null, null, null, null, null, null, null, customType2, null, null, null, 1919, null), null, null, null, null, null, null, null, null, "ebd_recents", null, null, 1791, null), null, null, null, null, null, null, null, null, null, SFMiYa.PREF_RECENTS, null, 1535, null));
    }

    public final void znIff(String dataFound) {
        Intrinsics.checkNotNullParameter(dataFound, "dataFound");
        lLajV96G(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(ueK9oLv("paste sheet proceed button clicked"), null, null, null, U080F.eszJ2B0a.c1pvtY(), null, null, null, null, null, null, null, 2039, null), null, null, null, null, this.copyPasteSheetTrigger, null, null, null, null, null, null, 2031, null), null, null, null, null, null, dataFound, null, null, null, null, null, 2015, null));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String qLLw0g;
        public final String rjljd6i;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public MY3jR(String eventCategory, String eventDescription, String screenName, String action, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(eventDescription, "eventDescription");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(action, "action");
            this.eszJ2B0a = eventCategory;
            this.aXYSYCVY = eventDescription;
            this.eLbhX59K = screenName;
            this.zDWsfFRp = action;
            this.ivfTYNl = str;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = str4;
            this.rjljd6i = str5;
            this.zPJpxWz = str6;
            this.qLLw0g = str7;
        }

        public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = mY3jR.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                str2 = mY3jR.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                str3 = mY3jR.eLbhX59K;
            }
            if ((i10 & 8) != 0) {
                str4 = mY3jR.zDWsfFRp;
            }
            if ((i10 & 16) != 0) {
                str5 = mY3jR.ivfTYNl;
            }
            if ((i10 & 32) != 0) {
                str6 = mY3jR.osx7Pl0E;
            }
            if ((i10 & 64) != 0) {
                str7 = mY3jR.dUI84;
            }
            if ((i10 & 128) != 0) {
                str8 = mY3jR.oZ7qYn;
            }
            if ((i10 & 256) != 0) {
                str9 = mY3jR.rjljd6i;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str10 = mY3jR.zPJpxWz;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                str11 = mY3jR.qLLw0g;
            }
            String str12 = str10;
            String str13 = str11;
            String str14 = str8;
            String str15 = str9;
            String str16 = str6;
            String str17 = str7;
            String str18 = str5;
            String str19 = str3;
            return mY3jR.eszJ2B0a(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
        }

        public final String dUI84() {
            return this.osx7Pl0E;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g);
        }

        public final MY3jR eszJ2B0a(String eventCategory, String eventDescription, String screenName, String action, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(eventDescription, "eventDescription");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(action, "action");
            return new MY3jR(eventCategory, eventDescription, screenName, action, str, str2, str3, str4, str5, str6, str7);
        }

        public int hashCode() {
            int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
            String str = this.ivfTYNl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.osx7Pl0E;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.dUI84;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.oZ7qYn;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.rjljd6i;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.zPJpxWz;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.qLLw0g;
            return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.qLLw0g;
        }

        public final String oZ7qYn() {
            return this.dUI84;
        }

        public final String osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final String q1ORKN() {
            return this.eLbhX59K;
        }

        public final String qLLw0g() {
            return this.zPJpxWz;
        }

        public final String rjljd6i() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "EBDPulseEvent(eventCategory=" + this.eszJ2B0a + ", eventDescription=" + this.aXYSYCVY + ", screenName=" + this.eLbhX59K + ", action=" + this.zDWsfFRp + ", label1=" + this.ivfTYNl + ", label2=" + this.osx7Pl0E + ", label3=" + this.dUI84 + ", label4=" + this.oZ7qYn + ", label5=" + this.rjljd6i + ", label6=" + this.zPJpxWz + ", eventValue=" + this.qLLw0g + ")";
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public final String zPJpxWz() {
            return this.rjljd6i;
        }

        public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11);
        }
    }
}
