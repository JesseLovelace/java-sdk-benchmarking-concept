package com.gcs.benchmarking;

import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import com.google.common.collect.ImmutableMap;
import org.apache.commons.cli.*;


import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class DeleteObjectOp {
    public static void main(String[] args) throws Exception {
        Options options = new Options();
        options.addOption(new Option("bucket_name", true, "Bucket name"));
        options.addOption(new Option("object_names", true, "Object names"));

        CommandLineParser parser = new DefaultParser();
        CommandLine cmd = parser.parse(options, args);

        System.out.println(Arrays.toString(cmd.getOptions()));
        String bucketName = cmd.getOptionValue("bucket_name");
        String[] objectNames = cmd.getOptionValue("object_names").split(",");

        Storage storage = StorageOptions.grpc().build().getService();
        for (String objectName : objectNames) {
            ImmutableMap<String, String> extraHeaders = ImmutableMap.of();
            String object = objectName.split(":")[0];
            if(objectName.split(":").length > 1 ) {
                String cookie = objectName.split(":")[1];
             extraHeaders = ImmutableMap.of("cookie", cookie);
            }
            long start = System.currentTimeMillis();
            storage.delete(BlobId.of(bucketName, object), Storage.BlobSourceOption.extraHeaders(extraHeaders));
            long latency = System.currentTimeMillis() - start;
            System.out.println("Status:OK/Response code:200/Latency:" + latency+"/Start timestamp:" + start);
        }
    }
}
