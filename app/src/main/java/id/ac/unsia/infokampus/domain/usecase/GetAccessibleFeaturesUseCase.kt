package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.Feature
import id.ac.unsia.infokampus.domain.model.Session

/** Features shown on the dashboard grid for the signed-in role. */
class GetAccessibleFeaturesUseCase {
    operator fun invoke(session: Session): List<Feature> =
        Feature.entries.filter(session::canAccess)
}
