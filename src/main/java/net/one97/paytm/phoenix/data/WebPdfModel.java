package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import xkbswm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lnet/one97/paytm/phoenix/data/WebPdfModel;", "", "Ljava/io/File;", "directory", "", HawkEyeUtils.FILE_NAME, "Lxkbswm/AAnYcst$MY3jR;", "callback", "<init>", "(Ljava/io/File;Ljava/lang/String;Lxkbswm/AAnYcst$MY3jR;)V", "component1", "()Ljava/io/File;", "component2", "()Ljava/lang/String;", "component3", "()Lxkbswm/AAnYcst$MY3jR;", "copy", "(Ljava/io/File;Ljava/lang/String;Lxkbswm/AAnYcst$MY3jR;)Lnet/one97/paytm/phoenix/data/WebPdfModel;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/io/File;", "getDirectory", "Ljava/lang/String;", "getFileName", "Lxkbswm/AAnYcst$MY3jR;", "getCallback", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebPdfModel {
    public static final int $stable = 8;
    private final AAnYcst.MY3jR callback;
    private final File directory;
    private final String fileName;

    public WebPdfModel(File directory, String fileName, AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.directory = directory;
        this.fileName = fileName;
        this.callback = callback;
    }

    public static /* synthetic */ WebPdfModel copy$default(WebPdfModel webPdfModel, File file, String str, AAnYcst.MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = webPdfModel.directory;
        }
        if ((i10 & 2) != 0) {
            str = webPdfModel.fileName;
        }
        if ((i10 & 4) != 0) {
            mY3jR = webPdfModel.callback;
        }
        return webPdfModel.copy(file, str, mY3jR);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final File getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AAnYcst.MY3jR getCallback() {
        return this.callback;
    }

    public final WebPdfModel copy(File directory, String fileName, AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new WebPdfModel(directory, fileName, callback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPdfModel)) {
            return false;
        }
        WebPdfModel webPdfModel = (WebPdfModel) other;
        return Intrinsics.areEqual(this.directory, webPdfModel.directory) && Intrinsics.areEqual(this.fileName, webPdfModel.fileName) && Intrinsics.areEqual(this.callback, webPdfModel.callback);
    }

    public final AAnYcst.MY3jR getCallback() {
        return this.callback;
    }

    public final File getDirectory() {
        return this.directory;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public int hashCode() {
        return (((this.directory.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.callback.hashCode();
    }

    public String toString() {
        return "WebPdfModel(directory=" + this.directory + ", fileName=" + this.fileName + ", callback=" + this.callback + ")";
    }
}
