package com.paytm.android.chat.data.mapper;

import android.text.SpannableString;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import com.paytm.android.chat.data.models.messages.U080F;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public ChatMessageDataModel aXYSYCVY(p552s2.MY3jR value, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (value.getSyncState() == CPCSyncState.SYNCED) {
                ChatMessageDataModel chatMessageDataModelConstructFromDatabaseEntry = ChatMessageDataModel.constructFromDatabaseEntry(value, Boolean.FALSE, N2.MY3jR.eszJ2B0a().mK94T().getUserId(), z10);
                chatMessageDataModelConstructFromDatabaseEntry.readEngageEventSent = value.getReadEngageEventSent();
                Boolean showAnim = value.getShowAnim();
                chatMessageDataModelConstructFromDatabaseEntry.showAnim = showAnim != null ? showAnim.booleanValue() : true;
                chatMessageDataModelConstructFromDatabaseEntry.uniqueIdentifier = value.getUniqueIdentifier();
                chatMessageDataModelConstructFromDatabaseEntry.localUUID = value.getLocalUUID();
                chatMessageDataModelConstructFromDatabaseEntry.uniqueKey = value.getUniqueKey();
                chatMessageDataModelConstructFromDatabaseEntry.isLocallyMarkedAsPaid = Boolean.valueOf(value.getLocalPayStatus());
                return chatMessageDataModelConstructFromDatabaseEntry;
            }
            if (Intrinsics.areEqual(value.getCustomType(), "TRANSFER")) {
                return D2.AAnYcst.osx7Pl0E.zDWsfFRp(value);
            }
            U080F u080f = new U080F();
            try {
                u080f.customType = "text";
                u080f.message = SpannableString.valueOf(value.getMessageContent());
                u080f.requestId = value.getRequestId();
                u080f.messageType = PaytmDbTables$ContactLogColumns.USER;
                u080f.messageId = String.valueOf(value.getMessageId());
                u080f.createdAt = value.getCreatedAt();
                u080f.uniqueIdentifier = value.getUniqueIdentifier();
                u080f.localUUID = value.getLocalUUID();
                u080f.uniqueKey = value.getUniqueKey();
                Long createdAt = value.getCreatedAt();
                Intrinsics.checkNotNull(createdAt);
                u080f.time = createdAt.longValue();
                u080f.syncState = CPCSyncState.UNSYNCED;
                u080f.isLocallyMarkedAsPaid = Boolean.valueOf(value.getLocalPayStatus());
                u080f.viewType = 10;
                u080f.mentionTemplateMessage = value.getMentionMessageTemplateText();
                return u080f;
            } catch (Exception unused) {
                return u080f;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public final List eLbhX59K(List chatMessagesEntity) {
        Intrinsics.checkNotNullParameter(chatMessagesEntity, "chatMessagesEntity");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = chatMessagesEntity.iterator();
        while (it2.hasNext()) {
            ChatMessageDataModel chatMessageDataModelEszJ2B0a = eszJ2B0a.eszJ2B0a((p552s2.MY3jR) it2.next());
            if (chatMessageDataModelEszJ2B0a != null) {
                arrayList.add(chatMessageDataModelEszJ2B0a);
            }
        }
        return arrayList;
    }

    public ChatMessageDataModel eszJ2B0a(p552s2.MY3jR value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return aXYSYCVY(value, false);
    }
}
