package ru.iozee.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import ru.iozee.easprint.model.User;
import ru.iozee.easprint.service.UserData;

import javax.faces.context.FacesContext;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.*;

@Deprecated
public class SystemUtils {
    private static final Logger LOG = LoggerFactory.getLogger(SystemUtils.class);

    public static User getCurrentUser() {
        return ((UserData) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
    }

    private static Properties getApplicationProperties() throws IOException {
        Properties properties = new Properties();
        InputStream input = null;
        try {
            input = FacesContext.getCurrentInstance().getExternalContext().getResourceAsStream("/WEB-INF/classes/config/iozeeApplication.properties");
            properties.load(input);
            return properties;
        } finally {
            if (input != null) {
                try {
                    input.close();
                } catch (IOException e) {
                    LOG.error(e.getMessage(), e);
                }
            }
        }
    }

    public static String getProperty(String name) throws IOException {
        return getApplicationProperties().getProperty(name);
    }

    public static String getContextPath() {
        return FacesContext.getCurrentInstance().getExternalContext().getRealPath("");
    }

    public static <K, V extends Comparable<V>> Map<K, V> sortByValues(final Map<K, V> map) {
        if (map.isEmpty()) {
            return map;
        }
        Comparator<K> valueComparator = new Comparator<K>() {
            public int compare(K k1, K k2) {
                int compare = map.get(k2).compareTo(map.get(k1));
                if (compare == 0) {
                    return 1;
                } else {
                    return compare;
                }
            }
        };
        Map<K, V> sortedByValues = new TreeMap<K, V>(valueComparator);
        sortedByValues.putAll(map);
        return sortedByValues;
    }

    public static <K, V> List<Map.Entry<K, V>> getMapView(Map<K, V> map) {
        Set<Map.Entry<K, V>> entrySet = map.entrySet();
        return new ArrayList<Map.Entry<K, V>>(entrySet);
    }

    public static BigInteger factorial(int n) {
        BigInteger ret = BigInteger.ONE;
        for (int i = 1; i <= n; ++i) {
            ret = ret.multiply(BigInteger.valueOf(i));
        }
        return ret;
    }
}
