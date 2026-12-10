/*
 * Copyright 2024 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.apiplatformenvironmentdataapi.mocks

import scala.concurrent.Future

import org.mockito.{ArgumentMatchersSugar, MockitoSugar}

import uk.gov.hmrc.apiplatform.modules.apis.domain.models.*
import uk.gov.hmrc.apiplatformenvironmentdataapi.connectors.ApiDefinitionConnector

trait ApiDefinitionConnectorMockModule extends MockitoSugar with ArgumentMatchersSugar {

  val mockApiDefinitionConnector = mock[ApiDefinitionConnector]

  object FetchApi {

    def returns(api: ApiDefinition) =
      when(mockApiDefinitionConnector.fetchApi(*[ServiceName])(using *)).thenReturn(Future.successful(Some(api)))

    def returnsNone() =
      when(mockApiDefinitionConnector.fetchApi(*[ServiceName])(using *)).thenReturn(Future.successful(None))

    def fails() =
      when(mockApiDefinitionConnector.fetchApi(*[ServiceName])(using *)).thenReturn(Future.failed(new Exception("bang")))

    def verifyCalledWith(serviceName: ServiceName) =
      verify(mockApiDefinitionConnector).fetchApi(eqTo(serviceName))(using *)
  }
}
