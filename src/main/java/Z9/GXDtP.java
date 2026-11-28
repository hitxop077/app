package Z9;

import android.content.Context;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GXDtP extends ContinuationImpl {
    public final /* synthetic */ ANa7XE g7XfShe;
    public ANa7XE ihueSqAL;
    public StringBuilder jy5Wq;
    public /* synthetic */ Object qrcgs;
    public ScanConfiguration xqdx76rP;
    public Rule yDLVZ;
    public int yfQ3r;
    public Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXDtP(ANa7XE aNa7XE, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.g7XfShe = aNa7XE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.qrcgs = obj;
        this.yfQ3r |= Integer.MIN_VALUE;
        return this.g7XfShe.mTWLV(null, null, null, this);
    }
}
