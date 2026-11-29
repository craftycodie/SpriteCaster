package gg.codie.spritecaster.resourcepacks;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// Resource pack formats: the version number a pack declares in pack.mcmeta. Textures are laid out differently in
// some formats, so the format tells a pack's layout apart.
public final class PackFormat {
    // Since snapshot 23w14a the title is one image, not "MINEC" and "RAFT" one above the other.
    public static final int SINGLE_IMAGE_TITLE = 14;

    private PackFormat() {
    }

    // The format a pack was made for, from its pack.mcmeta. Null if it doesn't say.
    public static Integer fromPackMcmeta(String packMcmeta) {
        try {
            JSONObject pack = new JSONObject(packMcmeta).getJSONObject("pack");
            // pack_format is the format the pack was made for. Packs for 1.21.9 and later can give only a range.
            for (String key : new String[]{"pack_format", "max_format", "min_format"}) {
                Integer format = number(pack.opt(key));
                if (format != null) return format;
            }
        } catch (JSONException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    // The resource pack format of a Minecraft jar, from its version.json. Null if it doesn't say.
    public static Integer fromVersionJson(String versionJson) {
        try {
            // A number before 1.19 (e.g. 7), then {"resource": 13, ...}, then {"resource_major": 97, ...}.
            Object packVersion = new JSONObject(versionJson).opt("pack_version");
            if (packVersion instanceof JSONObject) {
                JSONObject resource = (JSONObject) packVersion;
                return number(resource.has("resource_major") ? resource.opt("resource_major") : resource.opt("resource"));
            }
            return number(packVersion);
        } catch (JSONException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    // A format is a number, or since 1.21.9 also [major, minor].
    private static Integer number(Object value) {
        if (value instanceof Number) return ((Number) value).intValue();
        if (value instanceof JSONArray && ((JSONArray) value).length() > 0) return number(((JSONArray) value).opt(0));
        return null;
    }
}
