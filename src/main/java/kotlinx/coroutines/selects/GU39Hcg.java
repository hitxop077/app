package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg implements W7Cnq5 {
    public final Function3 aXYSYCVY;
    public final Function3 eLbhX59K;
    public final Object eszJ2B0a;
    public final Function3 zDWsfFRp;

    public GU39Hcg(Object obj, Function3 function3, Function3 function4, Function3 function5) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = function3;
        this.eLbhX59K = function4;
        this.zDWsfFRp = function5;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Function3 aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Function3 eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Function3 eszJ2B0a() {
        return this.zDWsfFRp;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Object zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ GU39Hcg(Object obj, Function3 function3, Function3 function4, Function3 function5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, function3, function4, (i10 & 8) != 0 ? null : function5);
    }
}
