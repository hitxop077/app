package okhttp3.internal.platform;

import android.content.Context;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lokhttp3/internal/platform/PlatformInitializer;", "Ld3p77zx/AAnYcst;", "Lokhttp3/internal/platform/RFQ3AA8;", "<init>", "()V", "Landroid/content/Context;", "context", "eszJ2B0a", "(Landroid/content/Context;)Lokhttp3/internal/platform/RFQ3AA8;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlatformInitializer implements d3p77zx.AAnYcst {
    @Override // d3p77zx.AAnYcst
    public List dependencies() {
        return CollectionsKt.emptyList();
    }

    @Override // d3p77zx.AAnYcst
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w.eszJ2B0a.zDWsfFRp(context);
        return RFQ3AA8.eszJ2B0a.ivfTYNl();
    }
}
