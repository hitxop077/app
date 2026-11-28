package com.paytm.network.download;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/download/PostDownloadAction;", "", "<init>", "()V", "ReturnByteArray", "SaveToPath", "Lcom/paytm/network/download/PostDownloadAction$ReturnByteArray;", "Lcom/paytm/network/download/PostDownloadAction$SaveToPath;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PostDownloadAction {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/network/download/PostDownloadAction$ReturnByteArray;", "Lcom/paytm/network/download/PostDownloadAction;", "returnByteArray", "", "<init>", "(Z)V", "getReturnByteArray", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReturnByteArray extends PostDownloadAction {
        private final boolean returnByteArray;

        public ReturnByteArray() {
            this(false, 1, null);
        }

        public static /* synthetic */ ReturnByteArray copy$default(ReturnByteArray returnByteArray, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = returnByteArray.returnByteArray;
            }
            return returnByteArray.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getReturnByteArray() {
            return this.returnByteArray;
        }

        public final ReturnByteArray copy(boolean returnByteArray) {
            return new ReturnByteArray(returnByteArray);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReturnByteArray) && this.returnByteArray == ((ReturnByteArray) other).returnByteArray;
        }

        public final boolean getReturnByteArray() {
            return this.returnByteArray;
        }

        public int hashCode() {
            return Boolean.hashCode(this.returnByteArray);
        }

        public String toString() {
            return "ReturnByteArray(returnByteArray=" + this.returnByteArray + ")";
        }

        public ReturnByteArray(boolean z10) {
            super(null);
            this.returnByteArray = z10;
        }

        public /* synthetic */ ReturnByteArray(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/paytm/network/download/PostDownloadAction$SaveToPath;", "Lcom/paytm/network/download/PostDownloadAction;", "storageType", "Lcom/paytm/network/download/StorageType;", "<init>", "(Lcom/paytm/network/download/StorageType;)V", "getStorageType", "()Lcom/paytm/network/download/StorageType;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SaveToPath extends PostDownloadAction {
        private final StorageType storageType;

        public SaveToPath() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ SaveToPath copy$default(SaveToPath saveToPath, StorageType storageType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                storageType = saveToPath.storageType;
            }
            return saveToPath.copy(storageType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StorageType getStorageType() {
            return this.storageType;
        }

        public final SaveToPath copy(StorageType storageType) {
            Intrinsics.checkNotNullParameter(storageType, "storageType");
            return new SaveToPath(storageType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveToPath) && this.storageType == ((SaveToPath) other).storageType;
        }

        public final StorageType getStorageType() {
            return this.storageType;
        }

        public int hashCode() {
            return this.storageType.hashCode();
        }

        public String toString() {
            return "SaveToPath(storageType=" + this.storageType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveToPath(StorageType storageType) {
            super(null);
            Intrinsics.checkNotNullParameter(storageType, "storageType");
            this.storageType = storageType;
        }

        public /* synthetic */ SaveToPath(StorageType storageType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? StorageType.PRIVATE : storageType);
        }
    }

    public /* synthetic */ PostDownloadAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PostDownloadAction() {
    }
}
