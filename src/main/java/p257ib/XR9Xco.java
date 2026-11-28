package p257ib;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AL02fFI;
import kotlinx.coroutines.IJQvNt;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XR9Xco extends MNBnd implements AL02fFI {
    public final String gmzPK;
    public final Throwable vo5p9AUA;

    public /* synthetic */ XR9Xco(Throwable th2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, (i10 & 2) != 0 ? null : str);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    /* JADX INFO: renamed from: ajI4U, reason: merged with bridge method [inline-methods] */
    public Void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        iQPti();
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    public final Void iQPti() {
        String str;
        if (this.vo5p9AUA == null) {
            Jg4Z0Io9.zDWsfFRp();
            throw new KotlinNothingValueException();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.gmzPK;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb2.append(str);
        throw new IllegalStateException(sb2.toString(), this.vo5p9AUA);
    }

    @Override // kotlinx.coroutines.AL02fFI
    /* JADX INFO: renamed from: k1RnCK1W, reason: merged with bridge method [inline-methods] */
    public Void osx7Pl0E(long j10, SFMiYa sFMiYa) {
        iQPti();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public boolean n84TFkA9(CoroutineContext coroutineContext) {
        iQPti();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.AL02fFI
    public IJQvNt rJCQt16(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        iQPti();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.MNBnd, kotlinx.coroutines.UjGBKKw
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dispatchers.Main[missing");
        if (this.vo5p9AUA != null) {
            str = ", cause=" + this.vo5p9AUA;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // kotlinx.coroutines.MNBnd, kotlinx.coroutines.UjGBKKw
    public UjGBKKw zlPyDfl(int i10, String str) {
        iQPti();
        throw new KotlinNothingValueException();
    }

    public XR9Xco(Throwable th2, String str) {
        this.vo5p9AUA = th2;
        this.gmzPK = str;
    }

    @Override // kotlinx.coroutines.MNBnd
    public MNBnd cn2fu() {
        return this;
    }
}
