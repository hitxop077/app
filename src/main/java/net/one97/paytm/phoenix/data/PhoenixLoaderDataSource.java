package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.FileInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource;", "", "BundledAsset", "Uri", "LocalFilePath", "Default", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$BundledAsset;", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$Default;", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$LocalFilePath;", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$Uri;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixLoaderDataSource {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$BundledAsset;", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource;", "assetName", "", "<init>", "(Ljava/lang/String;)V", "getAssetName", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BundledAsset implements PhoenixLoaderDataSource {
        public static final int $stable = 0;
        private final String assetName;

        public BundledAsset(String assetName) {
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            this.assetName = assetName;
        }

        public static /* synthetic */ BundledAsset copy$default(BundledAsset bundledAsset, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bundledAsset.assetName;
            }
            return bundledAsset.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetName() {
            return this.assetName;
        }

        public final BundledAsset copy(String assetName) {
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            return new BundledAsset(assetName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BundledAsset) && Intrinsics.areEqual(this.assetName, ((BundledAsset) other).assetName);
        }

        public final String getAssetName() {
            return this.assetName;
        }

        public int hashCode() {
            return this.assetName.hashCode();
        }

        public String toString() {
            return "BundledAsset(assetName=" + this.assetName + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$Default;", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource;", "<init>", "()V", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Default implements PhoenixLoaderDataSource {
        public static final int $stable = 0;
        public static final Default INSTANCE = new Default();

        private Default() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Default);
        }

        public int hashCode() {
            return -742505635;
        }

        public String toString() {
            return "Default";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$LocalFilePath;", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource;", "customLoaderPath", "", "fileInputStream", "Ljava/io/FileInputStream;", "<init>", "(Ljava/lang/String;Ljava/io/FileInputStream;)V", "getCustomLoaderPath", "()Ljava/lang/String;", "getFileInputStream", "()Ljava/io/FileInputStream;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LocalFilePath implements PhoenixLoaderDataSource {
        public static final int $stable = 8;
        private final String customLoaderPath;
        private final FileInputStream fileInputStream;

        public LocalFilePath(String customLoaderPath, FileInputStream fileInputStream) {
            Intrinsics.checkNotNullParameter(customLoaderPath, "customLoaderPath");
            Intrinsics.checkNotNullParameter(fileInputStream, "fileInputStream");
            this.customLoaderPath = customLoaderPath;
            this.fileInputStream = fileInputStream;
        }

        public static /* synthetic */ LocalFilePath copy$default(LocalFilePath localFilePath, String str, FileInputStream fileInputStream, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = localFilePath.customLoaderPath;
            }
            if ((i10 & 2) != 0) {
                fileInputStream = localFilePath.fileInputStream;
            }
            return localFilePath.copy(str, fileInputStream);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCustomLoaderPath() {
            return this.customLoaderPath;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FileInputStream getFileInputStream() {
            return this.fileInputStream;
        }

        public final LocalFilePath copy(String customLoaderPath, FileInputStream fileInputStream) {
            Intrinsics.checkNotNullParameter(customLoaderPath, "customLoaderPath");
            Intrinsics.checkNotNullParameter(fileInputStream, "fileInputStream");
            return new LocalFilePath(customLoaderPath, fileInputStream);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalFilePath)) {
                return false;
            }
            LocalFilePath localFilePath = (LocalFilePath) other;
            return Intrinsics.areEqual(this.customLoaderPath, localFilePath.customLoaderPath) && Intrinsics.areEqual(this.fileInputStream, localFilePath.fileInputStream);
        }

        public final String getCustomLoaderPath() {
            return this.customLoaderPath;
        }

        public final FileInputStream getFileInputStream() {
            return this.fileInputStream;
        }

        public int hashCode() {
            return (this.customLoaderPath.hashCode() * 31) + this.fileInputStream.hashCode();
        }

        public String toString() {
            return "LocalFilePath(customLoaderPath=" + this.customLoaderPath + ", fileInputStream=" + this.fileInputStream + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource$Uri;", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderDataSource;", "customLoaderUri", "", "<init>", "(Ljava/lang/String;)V", "getCustomLoaderUri", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Uri implements PhoenixLoaderDataSource {
        public static final int $stable = 0;
        private final String customLoaderUri;

        public Uri(String customLoaderUri) {
            Intrinsics.checkNotNullParameter(customLoaderUri, "customLoaderUri");
            this.customLoaderUri = customLoaderUri;
        }

        public static /* synthetic */ Uri copy$default(Uri uri, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uri.customLoaderUri;
            }
            return uri.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCustomLoaderUri() {
            return this.customLoaderUri;
        }

        public final Uri copy(String customLoaderUri) {
            Intrinsics.checkNotNullParameter(customLoaderUri, "customLoaderUri");
            return new Uri(customLoaderUri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Uri) && Intrinsics.areEqual(this.customLoaderUri, ((Uri) other).customLoaderUri);
        }

        public final String getCustomLoaderUri() {
            return this.customLoaderUri;
        }

        public int hashCode() {
            return this.customLoaderUri.hashCode();
        }

        public String toString() {
            return "Uri(customLoaderUri=" + this.customLoaderUri + ")";
        }
    }
}
