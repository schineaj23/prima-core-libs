/*
 * Copyright 2019 PRImA Research Lab, University of Salford, United Kingdom
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.primaresearch.dla.page.io.xml;

import java.net.URL;

import org.primaresearch.io.xml.XmlFormatVersion;
import org.primaresearch.io.xml.XmlModelAndValidatorProvider;

/**
 * Provides access to models and validators for different PAGE XML schema versions.
 *
 * @author Christian Clausner
 *
 */
public class PageXmlModelAndValidatorProvider extends XmlModelAndValidatorProvider{


	/**
	 * Constructor for default schemas only
	 * @throws NoSchemasException Schema resources not found
	 */
	public PageXmlModelAndValidatorProvider() throws NoSchemasException {
		super();
	}

	/**
	 * Constructor for additional schema retrieval from a folder structure.<br>
	 *
	 * Example:<br>
	 * &nbsp;&nbsp;-schema<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;-2010-01-12<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;-pagecontent.xsd<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;-2010-03-19<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;-pagecontent.xsd<br>
	 *
	 * @param schemaRootFolder
	 * @param schemaFilename
	 * @throws NoSchemasException No schema files found at the given location.
	 */
	public PageXmlModelAndValidatorProvider(String schemaRootFolder, String schemaFilename) throws NoSchemasException {
		super(schemaRootFolder, schemaFilename);
	}

	/**
	 * Adds the internal default schemas to the list of schema sources.
	 */
	protected void addDefaultSchemas() {
		try {
			//2009-03-16
			addSchemaSource(new XmlFormatVersion("2009-03-16"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2009-03-16_pagecontent.xsd"),
					true);

			//2010-01-12
			addSchemaSource(	new XmlFormatVersion("2010-01-12"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2010-01-12_pagecontent.xsd"),
					true);

			//2010-03-19
			addSchemaSource(	new XmlFormatVersion("2010-03-19"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2010-03-19_pagecontent.xsd"),
					true);

			//2013-07-15
			addSchemaSource(	new XmlFormatVersion("2013-07-15"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2013-07-15_pagecontent.xsd"),
					true);

			//2016-07-15
			addSchemaSource(	new XmlFormatVersion("2016-07-15"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2016-07-15_pagecontent.xsd"),
					true);

			//2017-07-15
			addSchemaSource(	new XmlFormatVersion("2017-07-15"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2017-07-15_pagecontent.xsd"),
					true);

			//2018-07-15
			addSchemaSource(	new XmlFormatVersion("2018-07-15"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2018-07-15_pagecontent.xsd"),
					true);

			//2019-07-15
			addSchemaSource(	new XmlFormatVersion("2019-07-15"),
					getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/2019-07-15_pagecontent.xsd"),
					true);

			//Abbyy FineReader 10
			addSchemaSource(	new XmlFormatVersion("http://www.abbyy.com/FineReader_xml/FineReader10-schema-v1.xml"),
								new URL("http://www.abbyy.com/FineReader_xml/FineReader10-schema-v1.xml"),
								false);

			//ALTO (CCS), namespace http://schema.ccs-gmbh.com/ALTO.
			//Mapped to the CCS ALTO 1.4 schema (bundled locally, with a
			//targetNamespace added so it matches the instance namespace). 1.4 is a
			//superset of 1.1 and declares attributes such as Page/@PC that real CCS
			//exports use, so these files now validate instead of being rejected.
			addSchemaSource(	new XmlFormatVersion("http://schema.ccs-gmbh.com/ALTO"),
								getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/alto/alto-ccs-1-4.xsd"),
								false);

			//ALTO 2.1
			addSchemaSource(	new XmlFormatVersion("http://www.loc.gov/standards/alto/ns-v2#"),
								getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/alto/alto-v2.xsd"),
								false);

			//ALTO 3.0
			addSchemaSource(	new XmlFormatVersion("http://www.loc.gov/standards/alto/ns-v3#"),
								getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/alto/alto-v3.xsd"),
								false);

			//ALTO 4.0
			//addSchemaSource(	new XmlFormatVersion("http://www.loc.gov/standards/alto/ns-v4#"),
			//					new URL("http://www.loc.gov/standards/alto/v4/alto-4-0.xsd"),
			//					false);

			//ALTO 4.1
			addSchemaSource(	new XmlFormatVersion("http://www.loc.gov/standards/alto/ns-v4#"),
								getClass().getResource("/org/primaresearch/dla/page/io/xml/schema/alto/alto-v4-1.xsd"),
								false);

			//HOCR
			addSchemaSource(	new XmlFormatVersion("HOCR"),
								null,
								false);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
