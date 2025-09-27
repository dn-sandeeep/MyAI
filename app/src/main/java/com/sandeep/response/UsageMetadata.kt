package response

import com.sandeep.response.CandidatesTokensDetail
import com.sandeep.response.PromtTokensDetail
import kotlinx.serialization.Serializable

@Serializable
data class UsageMetadata(
    val candidatesTokenCount: Int,
    val candidatesTokensDetails: List<CandidatesTokensDetail>,
    val promptTokenCount: Int,
    val promptTokensDetails: List<PromtTokensDetail>,
    val totalTokenCount: Int
)