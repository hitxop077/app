package androidx.datastore.core;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RNKsLmd implements CoroutineContext.Element {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final String zYD7SXW6 = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";
    public final RNKsLmd njNibPNp;
    public final Lx1jI vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: androidx.datastore.core.RNKsLmd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0591MY3jR implements CoroutineContext.Key {
            public static final C0591MY3jR njNibPNp = new C0591MY3jR();
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RNKsLmd(RNKsLmd rNKsLmd, Lx1jI instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.njNibPNp = rNKsLmd;
        this.vo5p9AUA = instance;
    }

    public final void aXYSYCVY(HicDZW candidate) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        if (this.vo5p9AUA == candidate) {
            throw new IllegalStateException(zYD7SXW6.toString());
        }
        RNKsLmd rNKsLmd = this.njNibPNp;
        if (rNKsLmd != null) {
            rNKsLmd.aXYSYCVY(candidate);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return CoroutineContext.Element.DefaultImpls.fold(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return MY3jR.C0591MY3jR.njNibPNp;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.plus(this, coroutineContext);
    }
}
