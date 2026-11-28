package com.paytm.utility.permission;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $appContext;
    final /* synthetic */ List<String> $blockedList;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PermissionConsentDialogBase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1(Context context, PermissionConsentDialogBase permissionConsentDialogBase, List<String> list, Continuation<? super PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1> continuation) {
        super(2, continuation);
        this.$appContext = context;
        this.this$0 = permissionConsentDialogBase;
        this.$blockedList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1 permissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1 = new PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1(this.$appContext, this.this$0, this.$blockedList, continuation);
        permissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1.L$0 = obj;
        return permissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM429constructorimpl;
        Boolean bool;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.$appContext;
        PermissionConsentDialogBase permissionConsentDialogBase = this.this$0;
        List<String> list = this.$blockedList;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strPCNha = p497q7.Lx1jI.pCNha(context, "permissionsRequirement");
            Type type = new TypeToken<HashMap<String, Boolean>>() { // from class: com.paytm.utility.permission.PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1$1$type$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            HashMap map = (strPCNha == null || strPCNha.length() == 0) ? new HashMap() : (HashMap) permissionConsentDialogBase.gson.fromJson(strPCNha, type);
            for (String str : list) {
                Intrinsics.checkNotNull(map);
                ArrayList permissionsRequirementList = permissionConsentDialogBase.getPermissionsRequirementList();
                map.put(str, Boxing.boxBoolean((permissionsRequirementList == null || (bool = (Boolean) CollectionsKt.getOrNull(permissionsRequirementList, permissionConsentDialogBase.l67YuttP().indexOf(str))) == null) ? false : bool.booleanValue()));
            }
            p497q7.Lx1jI.aVvcBYIN(context, "permissionsRequirement", permissionConsentDialogBase.gson.toJson(map));
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
