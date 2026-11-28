package net.one97.paytm.pps;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/paytm/pps/APSCore;", "Ld3p77zx/AAnYcst;", "", "<init>", "()V", "Landroid/content/Context;", "context", "eszJ2B0a", "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APSCore implements d3p77zx.AAnYcst {
    @Override // d3p77zx.AAnYcst
    public /* bridge */ /* synthetic */ Object create(Context context) {
        eszJ2B0a(context);
        return Unit.INSTANCE;
    }

    @Override // d3p77zx.AAnYcst
    public List dependencies() {
        return CollectionsKt.emptyList();
    }

    public void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bv3FS.eszJ2B0a.mTWLV(context);
    }
}
