package net.one97.paytm.pluginupi.eventflux;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import net.one97.paytm.eventflux.model.ProfileState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/paytm/pluginupi/eventflux/ProfileStateAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "context", "eszJ2B0a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lnet/one97/paytm/eventflux/model/ProfileState;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileStateAdapter implements JsonDeserializer<ProfileState> {
    @Override // com.google.gson.JsonDeserializer
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ProfileState deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Boolean boolValueOf = null;
        JsonObject asJsonObject = json != null ? json.getAsJsonObject() : null;
        String asString = (asJsonObject == null || (jsonElement2 = asJsonObject.get("type")) == null) ? null : jsonElement2.getAsString();
        if (asJsonObject != null && (jsonElement = asJsonObject.get("value")) != null) {
            boolValueOf = Boolean.valueOf(jsonElement.getAsBoolean());
        }
        if (asString != null) {
            int iHashCode = asString.hashCode();
            if (iHashCode != -933953969) {
                if (iHashCode != -377372945) {
                    if (iHashCode == 992191783 && asString.equals("ProfileDeactivated")) {
                        return new ProfileState.ProfileDeactivated(boolValueOf != null ? boolValueOf.booleanValue() : false);
                    }
                } else if (asString.equals("BankAccountRemoved")) {
                    return new ProfileState.BankAccountRemoved(boolValueOf != null ? boolValueOf.booleanValue() : false);
                }
            } else if (asString.equals("DefaultAccountUpdated")) {
                return new ProfileState.DefaultAccountUpdated(boolValueOf != null ? boolValueOf.booleanValue() : false);
            }
        }
        throw new JsonParseException("Invalid ProfileState type");
    }
}
