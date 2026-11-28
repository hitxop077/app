package T9;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends Lambda implements Function0 {
    public final /* synthetic */ GU39Hcg ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(GU39Hcg gU39Hcg) {
        super(0);
        this.ihueSqAL = gU39Hcg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            RFQ3AA8 rfq3aa8 = GU39Hcg.eLbhX59K;
            LinkedHashMap linkedHashMapZDWsfFRp = RFQ3AA8.zDWsfFRp(GU39Hcg.aXYSYCVY(this.ihueSqAL));
            GU39Hcg gU39Hcg = this.ihueSqAL;
            LogUtil logUtil = LogUtil.INSTANCE;
            gU39Hcg.getClass();
            logUtil.getClass();
            return linkedHashMapZDWsfFRp;
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            this.ihueSqAL.getClass();
            LogUtil.error$default(logUtil2, "MultiDexHasher", e10.toString(), null, 4, null);
            return null;
        } catch (OutOfMemoryError e11) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            this.ihueSqAL.getClass();
            LogUtil.error$default(logUtil3, "MultiDexHasher", e11.toString(), null, 4, null);
            return null;
        }
    }
}
