/*
 * Copyright 2013 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package ratpack.test.handling;

import ratpack.func.Action;
import ratpack.handling.Handler;
import ratpack.launch.LaunchConfigBuilder;
import ratpack.registry.RegistrySpec;

import java.nio.file.Path;
import java.util.Map;

/**
 * Builds the context fot the invocation of a {@link Handler} (for unit testing handler implementations).
 *
 * @see ratpack.test.UnitTest#invoke(ratpack.handling.Handler, ratpack.func.Action)
 */
public interface RequestFixture {

  Invocation invoke(Handler handler) throws InvocationTimeoutException;

  RequestFixture header(String name, String value);

  RequestFixture body(byte[] bytes, String contentType);

  RequestFixture body(String text, String contentType);

  RequestFixture responseHeader(String name, String value);

  RequestFixture method(String method);

  RequestFixture uri(String uri);

  RequestFixture timeout(int timeout);

  RegistrySpec getRegistry();

  RequestFixture registry(Action<? super RegistrySpec> action) throws Exception;

  RequestFixture register(Object object);

  RequestFixture pathBinding(Map<String, String> pathTokens);

  RequestFixture pathBinding(String boundTo, String pastBinding, Map<String, String> pathTokens);

  RequestFixture launchConfig(Path baseDir, Action<? super LaunchConfigBuilder> action) throws Exception;

  RequestFixture launchConfig(Action<? super LaunchConfigBuilder> action) throws Exception;

}
