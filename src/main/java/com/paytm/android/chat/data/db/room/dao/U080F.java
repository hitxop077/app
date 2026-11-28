package com.paytm.android.chat.data.db.room.dao;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();

    public static final CharSequence mTWLV(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return "'" + it2 + "'";
    }

    public static final CharSequence oyaOvpOs(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return "'" + it2 + "'";
    }

    public static final CharSequence qLLw0g(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return "'" + it2 + "'";
    }

    public static final CharSequence rJCQt16(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return "'" + it2 + "'";
    }

    public static final CharSequence rtsRj(int i10) {
        return "'" + i10 + "'";
    }

    public static final CharSequence uTIfLNK0(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return "'" + it2 + "'";
    }

    public static final CharSequence yxejkub(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return "WHEN customType = '" + ((String) entry.getKey()) + "' THEN " + ((Number) entry.getValue()).intValue();
    }

    public static final CharSequence zPJpxWz(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return "WHEN customType = '" + ((String) entry.getKey()) + "' THEN " + ((Number) entry.getValue()).intValue();
    }

    public final String bsO5Vo(long j10, boolean z10) {
        return "\n            (CASE\n                WHEN " + (z10 ? 1 : 0) + " AND channels.isPinned THEN 1\n                ELSE channels.messagePreview_msgPreviewTimeStamp > " + j10 + "\n            END)\n        ";
    }

    public final String jAM6dcNA(List excludedCustomTypes, boolean z10, List excludedStatuses, boolean z11, Map payStatusPriorityMap) {
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        Intrinsics.checkNotNullParameter(excludedStatuses, "excludedStatuses");
        Intrinsics.checkNotNullParameter(payStatusPriorityMap, "payStatusPriorityMap");
        if (!z10) {
            return "1";
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(excludedStatuses, null, null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return U080F.rtsRj(((Integer) obj).intValue());
            }
        }, 31, null);
        return "\n            (" + (z11 ? 1 : 0) + " AND channels.isPinned) OR\n            channels.customType IN (" + CollectionsKt.joinToString$default(excludedCustomTypes, null, null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return U080F.oyaOvpOs((String) obj);
            }
        }, 31, null) + ") OR\n            " + VI3TfJlk.eszJ2B0a.aXYSYCVY(payStatusPriorityMap, strJoinToString$default) + "\n        ";
    }

    public final String n84TFkA9(boolean z10) {
        return z10 ? "OR (channels.customType = 'p2c::self_transfer')" : "";
    }

    public final String q1ORKN(List customChannelTypes, int i10) {
        String str;
        Intrinsics.checkNotNullParameter(customChannelTypes, "customChannelTypes");
        if (customChannelTypes.isEmpty()) {
            str = "";
        } else {
            str = "AND channels.customType IN (" + CollectionsKt.joinToString$default(customChannelTypes, null, null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return U080F.uTIfLNK0((String) obj);
                }
            }, 31, null) + ")";
        }
        return "\n            SELECT * FROM TBL_CHANNELS\n            WHERE channelUrl IN (\n                SELECT DISTINCT channels.channelUrl\n                FROM TBL_CHANNELS channels\n                    INNER JOIN DBChannelUserEntryCrossRef channelUsers ON channelUsers.channelUrl = channels.channelUrl\n                    INNER JOIN TBL_USERS users ON users.userPrimaryKey = channelUsers.userPrimaryKey\n                WHERE isValidChannel == 1\n                    AND isPinned == 1\n                    AND users.isMe = 0\n                    " + str + "\n                ORDER BY channels.isPinned DESC,\n                        channels.fishnetTs DESC,\n                        channels.messagePreview_msgPreviewTimeStamp DESC\n                LIMIT " + i10 + "\n            )\n            ORDER BY isPinned DESC, channelPinnedAt DESC, fishnetTs DESC, messagePreview_msgPreviewTimeStamp DESC\n        ";
    }

    public final String rjljd6i(List customChannelTypes, List excludedCustomTypes, int i10, boolean z10, List excludedStatuses, long j10, boolean z11, boolean z12, Map mapOfOrderByCustomType, Map customTypeWithWeights, boolean z13) {
        String str;
        Intrinsics.checkNotNullParameter(customChannelTypes, "customChannelTypes");
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        Intrinsics.checkNotNullParameter(excludedStatuses, "excludedStatuses");
        Intrinsics.checkNotNullParameter(mapOfOrderByCustomType, "mapOfOrderByCustomType");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        String str2 = z11 ? "" : "AND channels.syncState = 'SYNCED'";
        if (customTypeWithWeights.isEmpty()) {
            str = "";
        } else {
            str = "CASE " + CollectionsKt.joinToString$default(customTypeWithWeights.entrySet(), " ", null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return U080F.zPJpxWz((Map.Entry) obj);
                }
            }, 30, null) + " ELSE 0 END DESC, ";
        }
        String str3 = z13 ? "isPinned DESC, channelPinnedAt DESC, " : "";
        String str4 = z13 ? "channels.isPinned DESC," : "";
        return "\n            SELECT * FROM TBL_CHANNELS\n            WHERE channelUrl IN (\n                SELECT DISTINCT channels.channelUrl\n                FROM TBL_CHANNELS channels\n                    INNER JOIN DBChannelUserEntryCrossRef channelUsers ON channelUsers.channelUrl = channels.channelUrl\n                    INNER JOIN TBL_USERS users ON users.userPrimaryKey = channelUsers.userPrimaryKey\n                WHERE isValidChannel == 1\n                    AND users.isMe = 0\n                    " + str2 + "\n                    AND (" + bsO5Vo(j10, z12) + ")                 \n                    AND (" + jAM6dcNA(excludedCustomTypes, z10, excludedStatuses, z12, mapOfOrderByCustomType) + ")\n                    AND channels.customType IN (" + CollectionsKt.joinToString$default(customChannelTypes, null, null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return U080F.qLLw0g((String) obj);
            }
        }, 31, null) + ")\n                  \n                ORDER BY " + str4 + "\n                        channels.fishnetTs DESC,\n                        channels.messagePreview_msgPreviewTimeStamp DESC\n                LIMIT " + i10 + "\n            )\n            ORDER BY " + str + " " + str3 + " fishnetTs DESC, messagePreview_msgPreviewTimeStamp DESC\n        ";
    }

    public final String uYRSwDm(List customChannelTypes, List excludedCustomTypes, String query, String str, int i10, boolean z10, List excludedStatuses, long j10, boolean z11, boolean z12, boolean z13, Map payStatusPriorityMap, boolean z14, Map customTypeWithWeights, List filterUsersFromContactSearch, boolean z15, boolean z16) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(customChannelTypes, "customChannelTypes");
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(excludedStatuses, "excludedStatuses");
        Intrinsics.checkNotNullParameter(payStatusPriorityMap, "payStatusPriorityMap");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        Intrinsics.checkNotNullParameter(filterUsersFromContactSearch, "filterUsersFromContactSearch");
        String strSMxPLer = com.paytm.android.chat.Bv3FS.sMxPLer(query);
        if (z16) {
            str2 = "SUBSTR(users.phoneNumber, -4, 4) LIKE '" + strSMxPLer + "' OR\n                                users.phoneNumber = TRIM('" + strSMxPLer + "', '%')";
        } else {
            str2 = "SUBSTR(users.phoneNumber, 0, 4) LIKE '" + strSMxPLer + "' OR\n                                SUBSTR(users.phoneNumber, 8, 11) LIKE '" + strSMxPLer + "'";
        }
        String str5 = str2;
        String str6 = "(users.user_contact_phoneNumber IS NOT NULL OR\n                                users.shouldShowUnmaskedMobileNo = 1 OR\n                                (" + (z13 ? 1 : 0) + " AND users.shouldPersistUnMaskedPhoneNo))";
        if (z16) {
            str3 = "(((" + str6 + " OR NOT (INSTR(users.vpa, '@') > 10 AND\n                                SUBSTR(users.vpa, 1, INSTR(users.vpa, '@') - 1) NOT GLOB '*[^0-9]*')) AND LOWER(users.vpa) LIKE '" + strSMxPLer + "') OR\n                                ((INSTR(users.vpa, '@') > 10 AND\n                                SUBSTR(users.vpa, 1, INSTR(users.vpa, '@') - 1) NOT GLOB '*[^0-9]*') AND (LOWER(SUBSTR(users.vpa, INSTR(users.vpa, '@') - 4)) LIKE '" + strSMxPLer + "' OR\n                                LOWER(users.vpa) = TRIM('" + strSMxPLer + "', '%'))))";
        } else {
            str3 = "LOWER(users.vpa) LIKE '" + strSMxPLer + "'";
        }
        String str7 = str3;
        String str8 = z11 ? "" : "AND channels.syncState = 'SYNCED'";
        if (customTypeWithWeights.isEmpty()) {
            str4 = "";
        } else {
            str4 = "CASE " + CollectionsKt.joinToString$default(customTypeWithWeights.entrySet(), " ", null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return U080F.yxejkub((Map.Entry) obj);
                }
            }, 30, null) + " ELSE 0 END DESC, ";
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(filterUsersFromContactSearch, ", ", null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return U080F.mTWLV((String) obj);
            }
        }, 30, null);
        String str9 = z15 ? "isPinned DESC," : "";
        String str10 = z15 ? "channels.isPinned DESC," : "";
        return "\n            SELECT * FROM TBL_CHANNELS\n            WHERE channelUrl IN (\n                SELECT DISTINCT channels.channelUrl\n                FROM TBL_CHANNELS channels\n                    INNER JOIN DBChannelUserEntryCrossRef channelUsers ON channelUsers.channelUrl = channels.channelUrl\n                    INNER JOIN TBL_USERS users ON users.userPrimaryKey = channelUsers.userPrimaryKey\n                WHERE isValidChannel == 1\n                    AND users.isMe = 0\n                    " + str8 + "\n                    AND channels.messagePreview_msgPreviewTimeStamp > " + j10 + "\n                    AND (" + jAM6dcNA(excludedCustomTypes, z10, excludedStatuses, z12, payStatusPriorityMap) + ")\n                    AND channels.customType IN (" + CollectionsKt.joinToString$default(customChannelTypes, null, null, null, 0, null, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return U080F.rJCQt16((String) obj);
            }
        }, 31, null) + ")\n                    AND (\n                        LOWER(channels.name) LIKE '" + strSMxPLer + "' OR\n                        LOWER(channels.channelMeta_channelName) LIKE '" + strSMxPLer + "' OR\n                        LOWER(users.sendbirdUserName) LIKE '" + strSMxPLer + "' OR\n                        LOWER(users.userMeta_name) LIKE '" + strSMxPLer + "' OR\n                        LOWER(users.verifiedName) LIKE '" + strSMxPLer + "' OR\n                        LOWER(users.name) LIKE '" + strSMxPLer + "' OR\n                        " + str7 + " OR\n                        LOWER(users.maskedAccNo) LIKE '" + strSMxPLer + "' OR\n                        LOWER(users.bankName) LIKE '" + strSMxPLer + "' OR                \n                        LOWER(users.type) = '" + str + "' OR\n                        (\n                            users.type NOT IN (" + strJoinToString$default + ") AND (\n                            LOWER(users.user_contact_name) LIKE '" + strSMxPLer + "' OR\n                            (users.shouldShowUnmaskedMobileNo = 1 AND users.phoneNumber LIKE '" + strSMxPLer + "') OR\n                            (" + (z13 ? 1 : 0) + " AND users.shouldPersistUnMaskedPhoneNo AND users.phoneNumber LIKE '" + strSMxPLer + "') OR\n                            (users.user_contact_phoneNumber IS NOT NULL AND users.phoneNumber LIKE '" + strSMxPLer + "') OR\n                            (users.user_contact_phoneNumber IS NULL AND (\n                                " + str5 + "))\n                            )\n                        )\n                    )\n                    " + n84TFkA9(z14) + "\n                ORDER BY " + str10 + "\n                        channels.messagePreview_msgPreviewTimeStamp DESC\n                LIMIT " + i10 + "\n            )\n            ORDER BY " + str4 + " " + str9 + " messagePreview_msgPreviewTimeStamp DESC\n        ";
    }
}
