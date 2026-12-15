# Provenance

The origin of this examples is derived from 

```
Elton, Nomer, & Preston. (2026). Versioned Archive and Review of Biotic Interactions and Taxon Names Found within urn:lsid:checklistbank.org:dataset:1032 hash://md5/ee05cede0fee82457afcd677ba42abca. Zenodo. https://doi.org/10.5281/zenodo.23758990
```

and retrieved via

```
preston ls --algo md5 --anchor hash://md5/ee05cede0fee82457afcd677ba42abca --remote https://zenodo.org
```

```
<https://preston.guoda.bio> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#SoftwareAgent> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<https://preston.guoda.bio> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Agent> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<https://preston.guoda.bio> <http://purl.org/dc/terms/description> "Preston is a software program that finds, archives and provides access to biodiversity datasets."@en <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Activity> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> <http://purl.org/dc/terms/description> "An event that (re-) processes existing biodiversity datasets graphs and their provenance."@en <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> <http://www.w3.org/ns/prov#startedAtTime> "2026-10-27T15:20:36.228Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> <http://www.w3.org/ns/prov#wasStartedBy> <https://preston.guoda.bio> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<https://doi.org/10.5281/zenodo.1410543> <http://www.w3.org/ns/prov#usedBy> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<https://doi.org/10.5281/zenodo.1410543> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://purl.org/dc/dcmitype/Software> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<https://doi.org/10.5281/zenodo.1410543> <http://purl.org/dc/terms/bibliographicCitation> "Jorrit Poelen, Icaro Alzuru, & Michael Elliott. 2018-2024. Preston: a biodiversity dataset tracker (Version 0.11.1@f7283a750e62173165a0b273092505fa634cb5b0) [Software]. Zenodo. https://doi.org/10.5281/zenodo.1410543"@en <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<urn:uuid:0659a54f-b713-4f86-a917-5be166a14110> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Entity> <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<urn:uuid:0659a54f-b713-4f86-a917-5be166a14110> <http://purl.org/dc/terms/description> "A biodiversity dataset graph archive."@en <urn:uuid:7d079571-3390-4a93-9dca-2b54c8258879> .
<https://globalbioticinteractions.org/elton> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#SoftwareAgent> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<https://globalbioticinteractions.org/elton> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Agent> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<https://globalbioticinteractions.org/elton> <http://purl.org/dc/terms/description> "Elton helps to access, review and index existing species interaction datasets."@en <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Activity> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <http://purl.org/dc/terms/description> "Tracking the origins of species interaction dataset"@en <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <http://www.w3.org/ns/prov#startedAtTime> "2026-10-27T15:21:40.028Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <http://www.w3.org/ns/prov#wasStartedBy> <https://globalbioticinteractions.org/elton> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<https://zenodo.org/doi/10.5281/zenodo.998263> <http://www.w3.org/ns/prov#usedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<https://zenodo.org/doi/10.5281/zenodo.998263> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://purl.org/dc/dcmitype/Software> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<https://zenodo.org/doi/10.5281/zenodo.998263> <http://purl.org/dc/terms/bibliographicCitation> "Jorrit Poelen, Tobias Kuhn & Katrin Leinweber. (2017/2024). globalbioticinteractions/elton: 0.17.2. Zenodo. https://zenodo.org/doi/10.5281/zenodo.998263"@en <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<urn:uuid:0659a54f-b713-4f86-a917-5be166a14110> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Entity> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<urn:uuid:0659a54f-b713-4f86-a917-5be166a14110> <http://purl.org/dc/terms/description> "A biodiversity dataset graph archive."@en <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> .
<hash://md5/603547974eb21f3477e2c4147b10b0d3> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<hash://md5/603547974eb21f3477e2c4147b10b0d3> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<urn:uuid:29410850-9eea-47a7-9718-3c906807073d> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:22:25.645Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<urn:uuid:29410850-9eea-47a7-9718-3c906807073d> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<urn:uuid:29410850-9eea-47a7-9718-3c906807073d> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<urn:uuid:29410850-9eea-47a7-9718-3c906807073d> <http://www.w3.org/ns/prov#used> <https://api.checklistbank.org/dataset/1032/archive.zip> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<urn:lsid:checklistbank.org:dataset:1032> <http://www.w3.org/ns/prov#wasAssociatedWith> <https://api.checklistbank.org/dataset/1032/archive.zip> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<https://api.checklistbank.org/dataset/1032/archive.zip> <http://purl.org/dc/elements/1.1/format> "application/globi" <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<https://api.checklistbank.org/dataset/1032/archive.zip> <http://purl.org/pav/hasVersion> <hash://md5/603547974eb21f3477e2c4147b10b0d3> <urn:uuid:29410850-9eea-47a7-9718-3c906807073d> .
<hash://md5/fbf7cb29b8b2ee9f13d32ff41b9e8120> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> .
<hash://md5/fbf7cb29b8b2ee9f13d32ff41b9e8120> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> .
<urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:22:29.292Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> .
<urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> .
<urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> .
<urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Name.tsv> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Name.tsv> <http://purl.org/pav/hasVersion> <hash://md5/fbf7cb29b8b2ee9f13d32ff41b9e8120> <urn:uuid:e823691a-9e6a-4254-9304-284cda1dcf13> .
<hash://md5/cb4f5aa5c4414c8a442dd0444f9d511b> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> .
<hash://md5/cb4f5aa5c4414c8a442dd0444f9d511b> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> .
<urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:22:34.860Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> .
<urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> .
<urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> .
<urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Taxon.tsv> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Taxon.tsv> <http://purl.org/pav/hasVersion> <hash://md5/cb4f5aa5c4414c8a442dd0444f9d511b> <urn:uuid:7d2e33be-b9c5-4f97-aba5-a78bbcf8f793> .
<hash://md5/70fe33fc447a3592f9539c01f0ba7717> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> .
<hash://md5/70fe33fc447a3592f9539c01f0ba7717> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> .
<urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:00.394Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> .
<urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> .
<urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> .
<urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/SpeciesInteraction.tsv> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/SpeciesInteraction.tsv> <http://purl.org/pav/hasVersion> <hash://md5/70fe33fc447a3592f9539c01f0ba7717> <urn:uuid:2d277a7c-114d-44db-bf15-226fd9034118> .
<hash://md5/e8715418f0a2815aa04d82bb7dfeea55> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> .
<hash://md5/e8715418f0a2815aa04d82bb7dfeea55> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> .
<urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:08.710Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> .
<urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> .
<urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> .
<urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Reference.tsv> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Reference.tsv> <http://purl.org/pav/hasVersion> <hash://md5/e8715418f0a2815aa04d82bb7dfeea55> <urn:uuid:9abc704a-58ec-4e50-902b-5f3843526655> .
<hash://md5/13a63d143c51cef514a45c4b3a41d60b> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> .
<hash://md5/13a63d143c51cef514a45c4b3a41d60b> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> .
<urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:10.854Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> .
<urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> .
<urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> .
<urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/metadata.yaml> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/metadata.yaml> <http://purl.org/pav/hasVersion> <hash://md5/13a63d143c51cef514a45c4b3a41d60b> <urn:uuid:c00b0ebe-c130-46ef-a00e-2cbcaeee01b2> .
<hash://md5/cb4f5aa5c4414c8a442dd0444f9d511b> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> .
<hash://md5/cb4f5aa5c4414c8a442dd0444f9d511b> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> .
<urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:18.481Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> .
<urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> .
<urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> .
<urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Taxon.tsv> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Taxon.tsv> <http://purl.org/pav/hasVersion> <hash://md5/cb4f5aa5c4414c8a442dd0444f9d511b> <urn:uuid:a49aa754-1a11-49fe-9e15-7154da8bdbac> .
<hash://md5/e8715418f0a2815aa04d82bb7dfeea55> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> .
<hash://md5/e8715418f0a2815aa04d82bb7dfeea55> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> .
<urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:21.935Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> .
<urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> .
<urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> .
<urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Reference.tsv> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Reference.tsv> <http://purl.org/pav/hasVersion> <hash://md5/e8715418f0a2815aa04d82bb7dfeea55> <urn:uuid:74b5ab67-19d3-4b9e-abe1-ebb4b45fdafd> .
<hash://md5/fbf7cb29b8b2ee9f13d32ff41b9e8120> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> .
<hash://md5/fbf7cb29b8b2ee9f13d32ff41b9e8120> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> .
<urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:46.831Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> .
<urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> .
<urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> .
<urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> <http://www.w3.org/ns/prov#used> <zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Name.tsv> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> .
<zip:hash://md5/603547974eb21f3477e2c4147b10b0d3!/Name.tsv> <http://purl.org/pav/hasVersion> <hash://md5/fbf7cb29b8b2ee9f13d32ff41b9e8120> <urn:uuid:fc17519a-a37f-4632-a1a9-0c2244ac9fca> .
<hash://md5/7ca7a3bcf432c4244759cf1aed2f444c> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> .
<hash://md5/7ca7a3bcf432c4244759cf1aed2f444c> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> .
<urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:47.308Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> .
<urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> .
<urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> .
<urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> <http://www.w3.org/ns/prov#used> <classpath:/org/globalbioticinteractions/interaction_types_ignored.csv> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> .
<classpath:/org/globalbioticinteractions/interaction_types_ignored.csv> <http://purl.org/pav/hasVersion> <hash://md5/7ca7a3bcf432c4244759cf1aed2f444c> <urn:uuid:d9fb1a9e-b6f2-4aa6-a778-0e188b3ac1e7> .
<hash://md5/13e829af977cca031d58c73fa2000ed9> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> .
<hash://md5/13e829af977cca031d58c73fa2000ed9> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> .
<urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:47.349Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> .
<urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> .
<urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> .
<urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> <http://www.w3.org/ns/prov#used> <classpath:/org/globalbioticinteractions/interaction_types_mapping.csv> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> .
<classpath:/org/globalbioticinteractions/interaction_types_mapping.csv> <http://purl.org/pav/hasVersion> <hash://md5/13e829af977cca031d58c73fa2000ed9> <urn:uuid:18c3894f-81d6-42a9-96a0-2d9649124720> .
<hash://md5/8985fd563972e3369829d0b5d6f0df1f> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> .
<hash://md5/8985fd563972e3369829d0b5d6f0df1f> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> .
<urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:47.371Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> .
<urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> .
<urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> .
<urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> <http://www.w3.org/ns/prov#used> <classpath:/org/globalbioticinteractions/interaction_types_ro_unmapped.csv> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> .
<classpath:/org/globalbioticinteractions/interaction_types_ro_unmapped.csv> <http://purl.org/pav/hasVersion> <hash://md5/8985fd563972e3369829d0b5d6f0df1f> <urn:uuid:75d424a3-ce36-4f9b-ab93-96bef124589c> .
<hash://md5/fac610b7ad37b44640782f023dbc3b5e> <http://www.w3.org/ns/prov#wasGeneratedBy> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> .
<hash://md5/fac610b7ad37b44640782f023dbc3b5e> <http://www.w3.org/ns/prov#qualifiedGeneration> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> .
<urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> <http://www.w3.org/ns/prov#generatedAtTime> "2026-10-27T15:23:47.395Z"^^<http://www.w3.org/2001/XMLSchema#dateTime> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> .
<urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> <http://www.w3.org/1999/02/22-rdf-syntax-ns#type> <http://www.w3.org/ns/prov#Generation> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> .
<urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> <http://www.w3.org/ns/prov#wasInformedBy> <urn:uuid:c87423f4-0745-418f-a681-8b361757c05e> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> .
<urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> <http://www.w3.org/ns/prov#used> <classpath:/org/globalbioticinteractions/interaction_types_ro.csv> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> .
<classpath:/org/globalbioticinteractions/interaction_types_ro.csv> <http://purl.org/pav/hasVersion> <hash://md5/fac610b7ad37b44640782f023dbc3b5e> <urn:uuid:84a9fdbd-d4eb-41bb-b3e0-5fa224332d94> .
```
