package com.paytm.android.chat.usecase.moneytransfer;

import android.content.Context;
import java.util.HashMap;
import kotlin.Triple;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface LNd998w {
    Triple aXYSYCVY(Context context, QLaNltKD qLaNltKD, MTSDKTransferDetail mTSDKTransferDetail, HashMap map, boolean z10);

    Triple eszJ2B0a(Context context, QLaNltKD qLaNltKD, ChatUserType chatUserType, String str, String str2, HashMap map, boolean z10);
}
