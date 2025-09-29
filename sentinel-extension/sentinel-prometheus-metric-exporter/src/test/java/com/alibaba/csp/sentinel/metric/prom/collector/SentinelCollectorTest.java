package com.alibaba.csp.sentinel.metric.prom.collector;

import com.alibaba.csp.sentinel.node.metric.MetricNode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SentinelCollectorTest {
    @Test
    public void testCollector(){
        SentinelCollector collector = new SentinelCollector();

        MetricNode node = new MetricNode();
        node.setPassQps(10);
        double val = collector.getTypeVal(node,"passQps");
        Assertions.assertEquals(val, 10,1e-4);
    }
}
