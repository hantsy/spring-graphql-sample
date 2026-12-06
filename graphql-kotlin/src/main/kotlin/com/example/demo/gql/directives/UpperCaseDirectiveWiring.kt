package com.example.demo.gql.directives

import com.expediagroup.graphql.generator.directives.KotlinFieldDirectiveEnvironment
import com.expediagroup.graphql.generator.directives.KotlinSchemaDirectiveWiring
import graphql.schema.DataFetcherFactories
import graphql.schema.GraphQLFieldDefinition
import java.util.*

class UpperCaseDirectiveWiring : KotlinSchemaDirectiveWiring {
    companion object {
        const val name = "uppercase"
    }

    override fun onField(environment: KotlinFieldDirectiveEnvironment): GraphQLFieldDefinition {

        val field = environment.element
        val dataFetcher = DataFetcherFactories
            .wrapDataFetcher(
                environment.getDataFetcher()
            ) { _, value -> if (value is String && value.isNotEmpty()) value.uppercase(Locale.getDefault()) else value }

        environment.setDataFetcher(dataFetcher)
        return field
    }
}
