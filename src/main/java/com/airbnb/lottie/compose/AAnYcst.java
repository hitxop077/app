package com.airbnb.lottie.compose;

import com.paytm.network.utils.RedirectTrail;
import kotlin.coroutines.Continuation;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface AAnYcst extends GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object aXYSYCVY(AAnYcst aAnYcst, com.airbnb.lottie.HicDZW hicDZW, float f10, int i10, boolean z10, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: snapTo");
            }
            if ((i11 & 1) != 0) {
                hicDZW = aAnYcst.jAM6dcNA();
            }
            if ((i11 & 2) != 0) {
                f10 = aAnYcst.rJCQt16();
            }
            if ((i11 & 4) != 0) {
                i10 = aAnYcst.eImdmIyv();
            }
            if ((i11 & 8) != 0) {
                z10 = !(f10 == aAnYcst.rJCQt16());
            }
            return aAnYcst.mK94T(hicDZW, f10, i10, z10, continuation);
        }

        public static /* synthetic */ Object eszJ2B0a(AAnYcst aAnYcst, com.airbnb.lottie.HicDZW hicDZW, int i10, int i11, boolean z10, float f10, JQAVH jqavh, float f11, boolean z11, HicDZW hicDZW2, boolean z12, boolean z13, Continuation continuation, int i12, Object obj) {
            JQAVH jqavh2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
            }
            int iEImdmIyv = (i12 & 2) != 0 ? aAnYcst.eImdmIyv() : i10;
            int iUTIfLNK0 = (i12 & 4) != 0 ? aAnYcst.uTIfLNK0() : i11;
            boolean zBsO5Vo = (i12 & 8) != 0 ? aAnYcst.bsO5Vo() : z10;
            float fUYRSwDm = (i12 & 16) != 0 ? aAnYcst.uYRSwDm() : f10;
            if ((i12 & 32) != 0) {
                aAnYcst.eTQUrp();
                jqavh2 = null;
            } else {
                jqavh2 = jqavh;
            }
            return aAnYcst.oyaOvpOs(hicDZW, iEImdmIyv, iUTIfLNK0, zBsO5Vo, fUYRSwDm, jqavh2, (i12 & 64) != 0 ? LNd998w.eLbhX59K(hicDZW, jqavh2, fUYRSwDm) : f11, (i12 & 128) != 0 ? false : z11, (i12 & 256) != 0 ? HicDZW.Immediately : hicDZW2, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z12, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z13, continuation);
        }
    }

    Object mK94T(com.airbnb.lottie.HicDZW hicDZW, float f10, int i10, boolean z10, Continuation continuation);

    Object oyaOvpOs(com.airbnb.lottie.HicDZW hicDZW, int i10, int i11, boolean z10, float f10, JQAVH jqavh, float f11, boolean z11, HicDZW hicDZW2, boolean z12, boolean z13, Continuation continuation);
}
