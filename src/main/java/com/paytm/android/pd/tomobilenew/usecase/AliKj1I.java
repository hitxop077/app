package com.paytm.android.pd.tomobilenew.usecase;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p524r4.QueryRule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AliKj1I implements PGzD6265 {
    public final com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR aXYSYCVY;
    public final AfGFIA eLbhX59K;
    public final O3.RFQ3AA8 eszJ2B0a;
    public final Context zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AliKj1I.this.eszJ2B0a(null, null, 0, null, null, null, null, this);
        }
    }

    public AliKj1I(O3.RFQ3AA8 communicator, com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR constructSuggestionDeeplink, AfGFIA perfTracesUseCase, Context context) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(constructSuggestionDeeplink, "constructSuggestionDeeplink");
        Intrinsics.checkNotNullParameter(perfTracesUseCase, "perfTracesUseCase");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = constructSuggestionDeeplink;
        this.eLbhX59K = perfTracesUseCase;
        this.zDWsfFRp = context;
    }

    public final boolean aXYSYCVY(QueryRule queryRule) {
        Integer limit = queryRule.getLimit();
        if (limit != null && limit.intValue() == 0) {
            GMtmhHQ.aXYSYCVY("Rule limit is 0, skipping this rule with id: " + queryRule.getRuleID(), "RuleValidation");
            return false;
        }
        String contactQuery = queryRule.getContactQuery();
        if (contactQuery != null && contactQuery.length() != 0) {
            return true;
        }
        GMtmhHQ.aXYSYCVY("Contact query is empty, skipping this rule with id: " + queryRule.getRuleID(), "RuleValidation");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0447  */
    /* JADX WARN: Code duplicated, block: B:102:0x0483  */
    /* JADX WARN: Code duplicated, block: B:104:0x0499  */
    /* JADX WARN: Code duplicated, block: B:106:0x04be  */
    /* JADX WARN: Code duplicated, block: B:109:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:113:0x0502  */
    /* JADX WARN: Code duplicated, block: B:115:0x051a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0564  */
    /* JADX WARN: Code duplicated, block: B:119:0x0567  */
    /* JADX WARN: Code duplicated, block: B:122:0x056f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0576  */
    /* JADX WARN: Code duplicated, block: B:127:0x057f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0582  */
    /* JADX WARN: Code duplicated, block: B:131:0x058a  */
    /* JADX WARN: Code duplicated, block: B:134:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:137:0x05aa A[PHI: r0
  0x05aa: PHI (r0v65 java.lang.String) = (r0v64 java.lang.String), (r0v75 java.lang.String) binds: [B:133:0x059f, B:135:0x05a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:140:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:143:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:146:0x05cb A[PHI: r0
  0x05cb: PHI (r0v69 java.lang.String) = (r0v68 java.lang.String), (r0v73 java.lang.String) binds: [B:142:0x05c0, B:144:0x05c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:149:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:150:0x05da  */
    /* JADX WARN: Code duplicated, block: B:155:0x0631 A[LOOP:2: B:153:0x062b->B:155:0x0631, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x0664  */
    /* JADX WARN: Code duplicated, block: B:159:0x0669  */
    /* JADX WARN: Code duplicated, block: B:162:0x067a  */
    /* JADX WARN: Code duplicated, block: B:163:0x067f  */
    /* JADX WARN: Code duplicated, block: B:166:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:28:0x0197  */
    /* JADX WARN: Code duplicated, block: B:30:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:35:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x020e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0213  */
    /* JADX WARN: Code duplicated, block: B:53:0x0246  */
    /* JADX WARN: Code duplicated, block: B:55:0x0282  */
    /* JADX WARN: Code duplicated, block: B:56:0x0285  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:95:0x0421  */
    /* JADX WARN: Code duplicated, block: B:97:0x0435  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x01cc, B:42:0x01fb], limit reached: 207 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0343 -> B:15:0x00c8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.paytm.android.pd.tomobilenew.usecase.PGzD6265
    public java.lang.Object eszJ2B0a(java.lang.String r81, java.util.List r82, int r83, java.lang.String r84, java.lang.String r85, java.lang.Long r86, com.paytm.android.pd.tomobilenew.usecase.VX4rr r87, kotlin.coroutines.Continuation r88) {
        /*
            Method dump skipped, instruction units count: 1977
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.AliKj1I.eszJ2B0a(java.lang.String, java.util.List, int, java.lang.String, java.lang.String, java.lang.Long, com.paytm.android.pd.tomobilenew.usecase.VX4rr, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
