package ru;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends ContinuationImpl {
    public int g7XfShe;
    public Context ihueSqAL;
    public Rule jy5Wq;
    public final /* synthetic */ MY3jR qrcgs;
    public /* synthetic */ Object xqdx76rP;
    public Iterator yDLVZ;
    public Activity zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(MY3jR mY3jR, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.qrcgs = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.xqdx76rP = obj;
        this.g7XfShe |= Integer.MIN_VALUE;
        return this.qrcgs.eszJ2B0a(null, null, null, this);
    }
}
