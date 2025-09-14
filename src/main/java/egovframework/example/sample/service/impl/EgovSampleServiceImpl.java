package egovframework.example.sample.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.example.sample.service.EgovSampleService;
import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

@Service("sampleService")
public class EgovSampleServiceImpl extends EgovAbstractServiceImpl implements
		EgovSampleService {

	static final Logger LOGGER = LoggerFactory.getLogger(EgovSampleServiceImpl.class);
	
	/** SampleDAO */
	// TODO ibatis 사용
//	@Resource(name = "sampleDAO")
//	SampleDAO sampleDAO;
	// TODO mybatis 사용
	@Resource(name="sampleMapper")
	SampleMapper sampleDAO;
	
			
	@Override
	public List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception {

		return sampleDAO.selectSampleList(searchVO);
	}

	@Override
	public int selectSampleListTotCnt(SampleDefaultVO searchVO) {
		
		return sampleDAO.selectSampleListTotCnt(searchVO);
	}
}
