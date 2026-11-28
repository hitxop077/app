package androidx.lifecycle;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class D4KLUvX implements Lazy {
    public final Function0 gmzPK;
    public final KClass njNibPNp;
    public final Function0 vo5p9AUA;
    public Q5YIo xINpNt2d;
    public final Function0 zYD7SXW6;

    public D4KLUvX(KClass viewModelClass, Function0 storeProducer, Function0 factoryProducer, Function0 extrasProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        Intrinsics.checkNotNullParameter(extrasProducer, "extrasProducer");
        this.njNibPNp = viewModelClass;
        this.vo5p9AUA = storeProducer;
        this.gmzPK = factoryProducer;
        this.zYD7SXW6 = extrasProducer;
    }

    public static final giothpj5.MY3jR.AAnYcst aXYSYCVY() {
        return giothpj5.MY3jR.AAnYcst.eLbhX59K;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Q5YIo getValue() {
        Q5YIo q5YIo = this.xINpNt2d;
        if (q5YIo != null) {
            return q5YIo;
        }
        Q5YIo q5YIoZDWsfFRp = KpPYc30.aXYSYCVY.eszJ2B0a((PNhZ1c) this.vo5p9AUA.invoke(), (KpPYc30.RFQ3AA8) this.gmzPK.invoke(), (giothpj5.MY3jR) this.zYD7SXW6.invoke()).zDWsfFRp(this.njNibPNp);
        this.xINpNt2d = q5YIoZDWsfFRp;
        return q5YIoZDWsfFRp;
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.xINpNt2d != null;
    }

    public /* synthetic */ D4KLUvX(KClass kClass, Function0 function0, Function0 function1, Function0 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, function0, function1, (i10 & 8) != 0 ? new Function0() { // from class: androidx.lifecycle.IJQvNt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return D4KLUvX.aXYSYCVY();
            }
        } : function2);
    }
}
