package net.one97.paytm.scanner.models.singleapi;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0007J\n\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/SingleAPIInterface;", "", "getQRInfo", "Lnet/one97/paytm/scanner/models/singleapi/CJRQRInfoResponse;", "isInvalidResponse", "", "getNativeJsonRequestSupported", "()Ljava/lang/Boolean;", "getResultFailed", "getResultFailedMsg", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SingleAPIInterface {
    Boolean getNativeJsonRequestSupported();

    CJRQRInfoResponse getQRInfo();

    Boolean getResultFailed();

    String getResultFailedMsg();

    boolean isInvalidResponse();
}
