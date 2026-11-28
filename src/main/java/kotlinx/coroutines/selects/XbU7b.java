package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b implements N1vNRFSd {
    public final Function3 aXYSYCVY;
    public final Function3 eLbhX59K;
    public final Object eszJ2B0a;
    public final Function3 zDWsfFRp;

    public XbU7b(Object obj, Function3 function3, Function3 function4) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = function3;
        this.eLbhX59K = function4;
        this.zDWsfFRp = Bv3FS.eszJ2B0a;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Function3 aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Function3 eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Function3 eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // kotlinx.coroutines.selects.HicDZW
    public Object zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ XbU7b(Object obj, Function3 function3, Function3 function4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, function3, (i10 & 4) != 0 ? null : function4);
    }
}
