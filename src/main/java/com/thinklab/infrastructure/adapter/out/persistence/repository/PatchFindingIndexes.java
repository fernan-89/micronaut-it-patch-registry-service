package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). A patch is one finding of a policy, however many times it
 * is reported, and the other serves the list.
 */
@Singleton
public class PatchFindingIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return PatchFindingMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "policyId", "patchRef"),
                        new IndexOptions().name("organisationId_1_policyId_1_patchRef_1").unique(true)),
                new IndexModel(Indexes.ascending("organisationId", "policyId", "status"),
                        new IndexOptions().name("organisationId_1_policyId_1_status_1")));
    }
}
