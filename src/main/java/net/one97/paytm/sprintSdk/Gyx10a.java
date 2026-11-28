package net.one97.paytm.sprintSdk;

import com.paytm.sprint.sdk.analytics.SprintPayloadSchemaDelegate;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Gyx10a implements SprintPayloadSchemaDelegate {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String str, String str2) {
            String str3 = "{\"$op\": \"add\", \"value\": \"{$.interactionData.values.itemIndex}\", \"addend\": 1}";
            String str4 = "{\"$op\": \"add\", \"value\": \"{$.parentItemIndex}\", \"addend\": 1}";
            return StringsKt.trimIndent("\n            {\n                \"eventName\": \"" + str + "\",\n                \"output\": {\n                    \"vertical_name\": \"{$.pageContext.vertical_name}\",\n                    \"Customer_Id\": \"{$.pageContext.context.user.user_id}\",\n                    \"screenName\": \"{$.pageContext.ga_key}\",\n                    \"event\": \"" + str + "\",\n                    \"ecommerce\": {\n                        \"" + str2 + "\": {\n                            \"promotions\": [{\n                                \"id\": \"{$.data.id}\",\n                                \"name\": {\"$op\": \"template\", \"format\": \"/-{0}\", \"args\": [\"{$.parentItem.views[0].type}\"]},\n                                \"title\": \"{$.parentItem.views[0].title}\",\n                                \"position\": {\"$op\": \"template\", \"format\": \"slot_{0}_{1}_{2}\", \"args\": [\n                                    " + str3 + ",\n                                    " + str4 + ",\n                                    \"{$.itemCount}\"\n                                ]},\n                                \"item_pos\": " + str3 + ",\n                                \"view_pos\": " + str4 + ",\n                                \"item_count\": \"{$.itemCount}\",\n                                \"creative\": {\"$op\": \"concat\", \"values\": [\"{$.pageContext.ga_category}\", \"{$.data.name}\"], \"separator\": \"/\"},\n                                \"view_id\": \"{$.parentItem.views[0].id}\",\n                                \"storefront_id\": \"{$.pageContext.page_id}\",\n                                \"request_id\": \"{$.pageContext.context.request_id}\",\n                                \"priority\": \"{$.data.priority}\",\n                                \"reason\": \"{$.data.reason}\",\n                                \"source\": \"{$.data.source}\",\n                                \"event_label5\" : \"sprint-sdk\",\n                                \"url\": \"{$.data.url}\"\n                            }]\n                        }\n                    }\n                }\n            }\n            ");
        }

        public MY3jR() {
        }
    }

    public Gyx10a() {
        MY3jR mY3jR = aXYSYCVY;
        this.eszJ2B0a = MapsKt.mapOf(TuplesKt.to("promotion_item_click", mY3jR.aXYSYCVY("promotionClick", p497q7.SFMiYa.PROMO_CLICK)), TuplesKt.to("promotion_item_impression", mY3jR.aXYSYCVY("promotionImpression", p497q7.SFMiYa.PROMO_VIEW)));
    }

    @Override // com.paytm.sprint.sdk.analytics.SprintPayloadSchemaDelegate
    public Object getSchemaForTag(String str, Continuation continuation) {
        String str2 = (String) this.eszJ2B0a.get(str);
        if (str2 == null) {
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("no schema registered for tag '" + str + "'");
        }
        return str2;
    }
}
