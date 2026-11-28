package net.one97.paytm.nativesdk.instruments.upicircle.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.instruments.upipush.model.ExpandedSubheader;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"mapToUpiCircleInstrumentUiState", "Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentUiState;", "detail", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "blocking", "Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentBlockingUi;", "isRowSelected", "", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpiCircleViewModelKt {
    public static final UpiCircleInstrumentUiState mapToUpiCircleInstrumentUiState(VpaBankAccountDetail vpaBankAccountDetail, UpiCircleInstrumentBlockingUi blocking, boolean z10) {
        SourceDetails sourceDetails;
        ExpandedSubheader expandedSubheader;
        SourceDetails sourceDetails2;
        Intrinsics.checkNotNullParameter(blocking, "blocking");
        String title = (vpaBankAccountDetail == null || (sourceDetails2 = vpaBankAccountDetail.getSourceDetails()) == null) ? null : sourceDetails2.getTitle();
        if (title == null) {
            title = "";
        }
        String text = (vpaBankAccountDetail == null || (sourceDetails = vpaBankAccountDetail.getSourceDetails()) == null || (expandedSubheader = sourceDetails.getExpandedSubheader()) == null) ? null : expandedSubheader.getText();
        return new UpiCircleInstrumentUiState(title, text != null ? text : "", vpaBankAccountDetail != null ? vpaBankAccountDetail.getBankLogoUrl() : null, blocking, z10);
    }
}
