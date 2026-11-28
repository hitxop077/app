package Xp;

import Cb.FjjWA4N;
import Cb.HUwff;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002()BC\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR0\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b$\u0010\u001d\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R0\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u001f\u0012\u0004\b&\u0010\u001d\u001a\u0004\b\u001e\u0010!\"\u0004\b%\u0010#¨\u0006*"}, d2 = {"LXp/W7Cnq5;", "", "", "seen0", "status", "", "", "errors", "LXp/RFQ3AA8;", "data", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(IILjava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "eLbhX59K", "(LXp/W7Cnq5;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "I", "getStatus", "()I", "setStatus", "(I)V", "getStatus$annotations", "()V", "aXYSYCVY", "Ljava/util/List;", "getErrors", "()Ljava/util/List;", "setErrors", "(Ljava/util/List;)V", "getErrors$annotations", "setData", "getData$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] zDWsfFRp = {null, new Cb.N1vNRFSd(HUwff.eszJ2B0a), new Cb.N1vNRFSd(RFQ3AA8.MY3jR.eszJ2B0a)};

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public List errors;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public List data;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public int status;

    /* JADX INFO: renamed from: Xp.W7Cnq5$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return MY3jR.eszJ2B0a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ W7Cnq5(int i10, int i11, List list, List list2, FjjWA4N fjjWA4N) {
        this.status = (i10 & 1) == 0 ? 0 : i11;
        if ((i10 & 2) == 0) {
            this.errors = null;
        } else {
            this.errors = list;
        }
        if ((i10 & 4) == 0) {
            this.data = null;
        } else {
            this.data = list2;
        }
    }

    public static final /* synthetic */ void eLbhX59K(W7Cnq5 self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = zDWsfFRp;
        if (output.rtsRj(serialDesc, 0) || self.status != 0) {
            output.eTQUrp(serialDesc, 0, self.status);
        }
        if (output.rtsRj(serialDesc, 1) || self.errors != null) {
            output.uTIfLNK0(serialDesc, 1, aAnYcstArr[1], self.errors);
        }
        if (!output.rtsRj(serialDesc, 2) && self.data == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 2, aAnYcstArr[2], self.data);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getData() {
        return this.data;
    }
}
