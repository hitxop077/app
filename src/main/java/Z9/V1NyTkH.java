package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class V1NyTkH extends Lambda implements Function0 {
    public static final V1NyTkH ihueSqAL = new V1NyTkH();

    public V1NyTkH() {
        super(0);
    }

    public static String ihueSqAL() {
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        return "[" + ANa7XE.bYzRfh(nativeInteractor.prop1()) + "|" + ANa7XE.bYzRfh(nativeInteractor.prop2()) + "|" + ANa7XE.bYzRfh(nativeInteractor.prop3()) + "]";
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return ihueSqAL();
    }
}
