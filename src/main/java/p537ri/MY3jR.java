package p537ri;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends IJRPaytmDataModel {
    public static final int $stable = 0;
    private final String error;
    private final String filePath;

    public MY3jR() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.filePath;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.error;
        }
        return mY3jR.copy(str, str2);
    }

    public final String component1() {
        return this.filePath;
    }

    public final String component2() {
        return this.error;
    }

    public final MY3jR copy(String str, String str2) {
        return new MY3jR(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.filePath, mY3jR.filePath) && Intrinsics.areEqual(this.error, mY3jR.error);
    }

    public final String getError() {
        return this.error;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public int hashCode() {
        String str = this.filePath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.error;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AudioFileDownloadModel(filePath=" + this.filePath + ", error=" + this.error + ")";
    }

    public MY3jR(String str, String str2) {
        this.filePath = str;
        this.error = str2;
    }

    public /* synthetic */ MY3jR(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) {
        return this;
    }
}
