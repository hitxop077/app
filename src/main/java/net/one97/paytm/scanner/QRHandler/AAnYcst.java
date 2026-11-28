package net.one97.paytm.scanner.QRHandler;

import android.content.Context;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static final void bsO5Vo(boolean z10, String qrString, boolean z11) {
        Intrinsics.checkNotNullParameter(qrString, "qrString");
        JQAVH.eszJ2B0a(z10, qrString, z11);
    }

    public final void aXYSYCVY(String str, boolean z10, long j10, String str2, String str3) {
        MY3jR.eszJ2B0a.aXYSYCVY(str, z10, j10, str2, str3);
    }

    public final void c1pvtY() {
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "swipe_down", "", 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void dUI84(String eventCategory, String event_action, String event_label, String str, Context context, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(event_label, "event_label");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        MY3jR.eszJ2B0a.ivfTYNl(eventCategory, event_action, event_label, str, context, screenName, verticalId);
    }

    public final void eImdmIyv() {
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "swipe_up", "", 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void eLbhX59K(boolean z10, String str, Long l10, long j10, int i10, String str2) {
        MY3jR.eszJ2B0a.eLbhX59K(z10, str, l10, j10, i10, str2);
    }

    public final Context eszJ2B0a() {
        Context context = Ec.MY3jR.eszJ2B0a().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void ivfTYNl() {
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        Context contextEszJ2B0a = eszJ2B0a();
        String scannerCoreRevampPulseScreenName = p454op.AAnYcst.zDWsfFRp().getScannerCoreRevampPulseScreenName();
        Intrinsics.checkNotNullExpressionValue(scannerCoreRevampPulseScreenName, "getScannerCoreRevampPulseScreenName(...)");
        mY3jR.osx7Pl0E("offline_payments_1", "auto_flash_on", "", 0L, contextEszJ2B0a, scannerCoreRevampPulseScreenName);
    }

    public final void jAM6dcNA(String label1, int i10) {
        Intrinsics.checkNotNullParameter(label1, "label1");
        MY3jR.eszJ2B0a.dUI84("offline_payments_1", "recent_icon_clicked", CollectionsKt.arrayListOf(label1, String.valueOf(i10)), 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void mTWLV() {
        LNd998w.eszJ2B0a.osx7Pl0E();
    }

    public final void n84TFkA9(boolean z10) {
        LNd998w.eszJ2B0a.oZ7qYn(z10);
    }

    public final void oZ7qYn() {
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "enter_mobile_number_clicked", "", 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void osx7Pl0E() {
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "contact_book_clicked", "", 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void oyaOvpOs() {
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "view_more_cta_clicked", "", 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void q1ORKN(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        MY3jR.eszJ2B0a.osx7Pl0E("international_payment", "international_qr_scanned", label, 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void qLLw0g(boolean z10) {
        LNd998w.eszJ2B0a.zDWsfFRp(z10);
    }

    public final void rJCQt16(String type, boolean z10) {
        Intrinsics.checkNotNullParameter(type, "type");
        LNd998w.eszJ2B0a.dUI84(type, z10);
    }

    public final void rjljd6i(boolean z10) {
        LNd998w.eszJ2B0a.aXYSYCVY(z10);
    }

    public final void rtsRj() {
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "recent_chat_viewed", "", 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void sMxPLer() {
        LNd998w.eszJ2B0a.rjljd6i();
    }

    public final void uTIfLNK0() {
        try {
            W7Cnq5 w7Cnq5UTIfLNK0 = new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_initialise").eszJ2B0a("my_qr_clicked").uTIfLNK0();
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(HicDZW.eszJ2B0a.ivfTYNl(), w7Cnq5UTIfLNK0.uYRSwDm());
            Objects.toString(w7Cnq5UTIfLNK0.uYRSwDm());
        } catch (Throwable th2) {
            th2.getMessage();
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    public final void uYRSwDm(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "non_payment_permission_shown", label, 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void yxejkub() {
        LNd998w.eszJ2B0a.ivfTYNl();
    }

    public final void zDWsfFRp(boolean z10, String qrType, long j10, String handler) {
        Intrinsics.checkNotNullParameter(qrType, "qrType");
        Intrinsics.checkNotNullParameter(handler, "handler");
        MY3jR.eszJ2B0a.zDWsfFRp(z10, qrType, j10, handler);
    }

    public final void zPJpxWz(boolean z10, boolean z11) {
        LNd998w.eszJ2B0a.eLbhX59K(z10, z11);
    }
}
