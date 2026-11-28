package Vg;

import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.v2.home.domain.usecase.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final C0212MY3jR aXYSYCVY = new C0212MY3jR(null);
    public static final int eLbhX59K = 8;
    public final SFMiYa eszJ2B0a;

    /* JADX INFO: renamed from: Vg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0212MY3jR {
        public /* synthetic */ C0212MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0212MY3jR() {
        }
    }

    public MY3jR(SFMiYa sendPulse) {
        Intrinsics.checkNotNullParameter(sendPulse, "sendPulse");
        this.eszJ2B0a = sendPulse;
    }

    public final void aXYSYCVY(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        qLLw0g("/uth_category_set_budget_flow", "set_category_budget_bottomsheet_opened", tag);
    }

    public final void bsO5Vo(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        qLLw0g("/uth_budget_summary_page", "budget_summary_page_set_now_clicked", tag);
    }

    public final void dUI84(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        qLLw0g("/uth_budget_landing_page", "set_budget_budget_summary_page_closed", action);
    }

    public final void eLbhX59K(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        qLLw0g("/uth_category_set_budget_flow", "set_category_budget_cross_icon_clicked", tag);
    }

    public final void eszJ2B0a(String source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        qLLw0g("/uth_budget_landing_page", "overall_budget_deleted_succesfully", source, String.valueOf(i10), String.valueOf(i11));
    }

    public final void ivfTYNl(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        qLLw0g("/uth_category_set_budget_flow", "set_category_budget_save_cta_clicked", tag, str);
    }

    public final void jAM6dcNA() {
        qLLw0g("/uth_budget_summary_page", "budget_summary_page_modify_delete_clicked", new String[0]);
    }

    public final void mTWLV(String str, String str2) {
        qLLw0g("/uth_set_budget_flow", "set_overall_budget_success", str, str2);
    }

    public final void n84TFkA9(String source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        qLLw0g("/uth_budget_summary_page", "budget_summary_page_opened", source, String.valueOf(i10), String.valueOf(i11));
    }

    public final void oZ7qYn() {
        qLLw0g("/uth_set_budget_flow", "overall_budget_set_reminders_allow_cta_clicked", new String[0]);
    }

    public final void osx7Pl0E(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        qLLw0g("/uth_category_set_budget_flow", "set_category_budget_success", tag, str);
    }

    public final void oyaOvpOs() {
        qLLw0g("/uth_budget_summary_page", "budget_summary_page_modify_edit_clicked", new String[0]);
    }

    public final void q1ORKN(String str, String backType) {
        Intrinsics.checkNotNullParameter(backType, "backType");
        qLLw0g("/uth_set_budget_flow", "set_overall_budget_back_clicked", str, backType);
    }

    public final void qLLw0g(String str, String str2, String... strArr) {
        this.eszJ2B0a.eszJ2B0a("uth_passbook", str2, strArr.length == 0 ? null : new ArrayList(ArraysKt.toList(strArr)), null, str);
    }

    public final void rJCQt16() {
        qLLw0g("/uth_budget_summary_page", "budget_summary_page_modify_clicked", new String[0]);
    }

    public final void rjljd6i() {
        qLLw0g("/uth_set_budget_flow", "overall_budget_set_reminders_pop_shown", new String[0]);
    }

    public final void rtsRj() {
        qLLw0g("/uth_budget_summary_page", "budget_summary_page_modify_delete_confirmed", new String[0]);
    }

    public final void uTIfLNK0(String str, String str2, String str3) {
        qLLw0g("/uth_set_budget_flow", "set_overall_budget_failed", str, str2, str3);
    }

    public final void uYRSwDm(String str, String str2) {
        qLLw0g("/uth_set_budget_flow", "set_overall_budget_proceed_clicked", str, str2);
    }

    public final void yxejkub(String str) {
        qLLw0g("/uth_set_budget_flow", "set_overall_budget_screen_opened", str);
    }

    public final void zDWsfFRp(String tag, String str, String str2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        qLLw0g("/uth_category_set_budget_flow", "set_category_budget_failed", tag, str, str2);
    }

    public final void zPJpxWz() {
        qLLw0g("/uth_set_budget_flow", "overall_budget_set_reminders_skip_cta_clicked", new String[0]);
    }
}
