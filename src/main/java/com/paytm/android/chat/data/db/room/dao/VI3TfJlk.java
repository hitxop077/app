package com.paytm.android.chat.data.db.room.dao;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

    public final String aXYSYCVY(Map payStatusPriorityMap, String excludedStatusList) {
        Intrinsics.checkNotNullParameter(payStatusPriorityMap, "payStatusPriorityMap");
        Intrinsics.checkNotNullParameter(excludedStatusList, "excludedStatusList");
        if (payStatusPriorityMap.isEmpty()) {
            return "channels.customType in (\n                'p2p::user',\n                'p2p::merchant',\n                'p2c::merchant',\n                'p2c::store',\n                'p2c::vpa',\n                'p2c::vpam',\n                'p2bk::bank',\n                'p2p::self')";
        }
        List list = (List) payStatusPriorityMap.get(ChannelCustomType.Types.P2C.STORE);
        if (list == null) {
            list = (List) payStatusPriorityMap.get("default");
        }
        String strEszJ2B0a = eszJ2B0a(list, excludedStatusList, "channels.customType in (\n                'p2p::user',\n                'p2p::merchant',\n                'p2c::merchant',\n                'p2c::store',\n                'p2c::vpa',\n                'p2c::vpam',\n                'p2bk::bank',\n                'p2p::self')");
        List list2 = (List) payStatusPriorityMap.get(ChannelCustomType.Types.P2C.VPAM);
        if (list2 == null) {
            list2 = (List) payStatusPriorityMap.get("default");
        }
        return "(CASE\n                    WHEN channels.customType == 'p2c::store' THEN " + strEszJ2B0a + "\n                    WHEN channels.customType == 'p2c::vpam' THEN " + eszJ2B0a(list2, excludedStatusList, "channels.customType in (\n                'p2p::user',\n                'p2p::merchant',\n                'p2c::merchant',\n                'p2c::store',\n                'p2c::vpa',\n                'p2c::vpam',\n                'p2bk::bank',\n                'p2p::self')") + "\n                    ELSE " + eszJ2B0a((List) payStatusPriorityMap.get("default"), excludedStatusList, "channels.customType in (\n                'p2p::user',\n                'p2p::merchant',\n                'p2c::merchant',\n                'p2c::store',\n                'p2c::vpa',\n                'p2c::vpam',\n                'p2bk::bank',\n                'p2p::self')") + "\n                END)";
    }

    public final String eszJ2B0a(List list, String excludedStatusList, String defaultCase) {
        Intrinsics.checkNotNullParameter(excludedStatusList, "excludedStatusList");
        Intrinsics.checkNotNullParameter(defaultCase, "defaultCase");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("0", "users.master_pay_status IS NOT NULL THEN users.master_pay_status NOT IN (" + excludedStatusList + ")"), TuplesKt.to("1", "channels.channelMeta_channelPayStatus IS NOT NULL THEN channels.channelMeta_channelPayStatus NOT IN (" + excludedStatusList + ")"), TuplesKt.to("2", "channels.lastPinnedMessage_messagePayStatus IS NOT NULL THEN channels.lastPinnedMessage_messagePayStatus NOT IN (" + excludedStatusList + ")"), TuplesKt.to("3", "users.pay_status IS NOT NULL THEN users.pay_status NOT IN (" + excludedStatusList + ")"));
        StringBuilder sb2 = new StringBuilder();
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            sb2.append(defaultCase);
        } else {
            sb2.append("(CASE ");
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                sb2.append("WHEN " + mapMapOf.get((String) it2.next()) + " ");
            }
            sb2.append("ELSE " + defaultCase + "  END)");
        }
        return sb2.toString();
    }
}
