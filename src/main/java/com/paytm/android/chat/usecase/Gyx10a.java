package com.paytm.android.chat.usecase;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ kotlinx.coroutines.flow.HicDZW eszJ2B0a(Gyx10a gyx10a, String str, p672w2.U080F u080f, IJRDataModel iJRDataModel, String str2, ChatPayeeUser chatPayeeUser, String str3, boolean z10, String str4, Boolean bool, String str5, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i10 & 4) != 0) {
                iJRDataModel = null;
            }
            if ((i10 & 8) != 0) {
                str2 = null;
            }
            if ((i10 & 16) != 0) {
                chatPayeeUser = null;
            }
            if ((i10 & 32) != 0) {
                str3 = null;
            }
            if ((i10 & 64) != 0) {
                z10 = true;
            }
            if ((i10 & 128) != 0) {
                str4 = "";
            }
            if ((i10 & 256) != 0) {
                bool = null;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str5 = null;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                z11 = false;
            }
            return gyx10a.eszJ2B0a(str, u080f, iJRDataModel, str2, chatPayeeUser, str3, z10, str4, bool, str5, z11);
        }
    }

    kotlinx.coroutines.flow.HicDZW eszJ2B0a(String str, p672w2.U080F u080f, IJRDataModel iJRDataModel, String str2, ChatPayeeUser chatPayeeUser, String str3, boolean z10, String str4, Boolean bool, String str5, boolean z11);
}
