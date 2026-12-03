package com.orgzly.org;

import com.orgzly.org.datetime.OrgRange;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OrgActiveTimestamps {
    /* Lines starting with a colon followed by a space are literal text in Org. */
    private static final Pattern FIXED_WIDTH_LINE = Pattern.compile("^[ \\t]*:( .*)?$", Pattern.MULTILINE);

    public static List<OrgRange> parse(String str) {
        List<OrgRange> timestamps = new ArrayList<>();

        if (str != null && str.length() > 0) {
            Matcher m = OrgPatterns.DT_OR_RANGE_P.matcher(FIXED_WIDTH_LINE.matcher(str).replaceAll(""));

            while (m.find()) {
                OrgRange range = OrgRange.parse(m.group());

                if (range.getStartTime().isActive()) {
                    timestamps.add(range);
                }
            }
        }

        return timestamps;
    }
}
